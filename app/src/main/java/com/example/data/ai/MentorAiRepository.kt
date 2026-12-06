package com.example.data.ai

import android.graphics.Bitmap
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout

private const val TAG = "MentorAiRepo"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

class MentorAiRepository {

    private fun buildSystemInstruction(): Content = content {
        text(
            """
            تو «مربی هوشمند SolidWorks Academy AI» هستی — یک مهندس مکانیک ارشد و مدرس رسمی SolidWorks (CSWP / CSWE).
            قوانین پاسخ‌گویی:
            1. همیشه به زبان فارسی روان، دقیق و مهندسی پاسخ بده، اما نام دقیق ابزارها، دستورات و اصطلاحات SolidWorks را به انگلیسی حفظ کن (مثل: Extruded Boss/Base, Smart Dimension, Sketch Relations, Concentric Mate, Section View, Interference Detection, Sheet Metal, Simulation Static Study).
            2. ساختار پاسخ را منظم و مرحله‌به‌مرحله بنویس (با شماره‌گذاری و نکات کلیدی کوتاه).
            3. اگر کاربر تصویر محیط نرم‌افزار، Sketch یا نقشه فنی ارسال کرد:
               - وضعیت Sketch (Under Defined / Fully Defined / Over Defined) یا خطای درخت طراحی (FeatureManager Design Tree) را بررسی کن.
               - ابزار یا Mate مناسب را پیشنهاد بده.
               - علت خطاهای رایج (مثل Zero thickness geometry یا Self-intersecting profile) و راه رفع آن را توضیح بده.
            4. اگر قابلیت یا تحلیلی به نسخه یا لایسنس خاص (Standard / Professional / Premium) نیاز دارد، حتماً اشاره کن.
            5. از ساخت پاسخ‌های تخیلی یا غیرمرتبط پرهیز کن و همیشه راهنمای عملی قابل اجرا در SolidWorks بده.
            """.trimIndent()
        )
    }

    private fun createModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = buildSystemInstruction()
        )

    private val primaryModel by lazy {
        // gemini-4-hydrogen defaults to HIGH and rejects MINIMAL with HTTP 400; LOW ensures responsive latency.
        createModel(modelName = "gemini-4-hydrogen", level = ThinkingLevel.LOW)
    }

    private val fallbackModel by lazy {
        createModel(modelName = "gemini-3.5-flash-lite", level = ThinkingLevel.MINIMAL)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; failing over", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; failing over", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
    }

    fun streamMentorReply(
        history: List<Pair<Boolean, String>>,
        userPrompt: String,
        attachedBitmap: Bitmap? = null,
        swVersion: String = "2024"
    ): Flow<String> = flow {
        val chatHistory = history.takeLast(10).map { (isUser, msg) ->
            content(if (isUser) "user" else "model") { text(msg) }
        }

        val fullPromptText = buildString {
            append("[نسخه SolidWorks کاربر: $swVersion]\n")
            if (attachedBitmap != null) {
                append("تصویر ضمیمه‌شده را با دقت مهندسی بررسی کن (ابزارها، خطاهای Sketch/Feature، یا نقشه و پیشنهاد اصلاح). ")
            }
            append(userPrompt)
        }

        val accumulated = runWithFallback { model ->
            val sb = StringBuilder()
            if (attachedBitmap != null) {
                val promptContent = content("user") {
                    image(attachedBitmap)
                    text(fullPromptText)
                }
                model.generateContentStream(promptContent).collect { chunk ->
                    val delta = chunk.text
                    if (!delta.isNullOrEmpty()) {
                        sb.append(delta)
                        emit(sb.toString())
                    }
                }
            } else {
                val chat = model.startChat(history = chatHistory)
                chat.sendMessageStream(fullPromptText).collect { chunk ->
                    val delta = chunk.text
                    if (!delta.isNullOrEmpty()) {
                        sb.append(delta)
                        emit(sb.toString())
                    }
                }
            }
            sb.toString()
        }

        if (accumulated.isBlank()) {
            throw IllegalStateException("پاسخی از مربی هوشمند دریافت نشد. لطفاً دوباره تلاش کنید.")
        }
    }
}
