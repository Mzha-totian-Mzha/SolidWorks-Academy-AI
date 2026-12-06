package com.example.ui.viewmodel

import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ai.MentorAiRepository
import com.example.data.curriculum.CurriculumLessons
import com.example.data.curriculum.CurriculumProjectsAndLibrary
import com.example.data.firebase.AcademyRepository
import com.example.data.model.Lesson
import com.example.data.model.MentorNote
import com.example.data.model.PracticalProject
import com.example.data.model.QuizAttempt
import com.example.data.model.UserProfile
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val TAG = "AcademyViewModel"
private const val STOP_TIMEOUT_MS = 5000L

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

data class MentorMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val hasImage: Boolean = false
)

data class MentorChatState(
    val messages: List<MentorMessage> = listOf(
        MentorMessage(
            id = "welcome",
            isUser = false,
            text = "سلام مهندس! من مربی هوشمند **SolidWorks Academy AI** هستم. هر سؤالی درباره Sketch، مدل‌سازی سه‌بعدی، Assembly، نقشه‌کشی GD&T، ورق‌کاری یا Simulation دارید بپرسید یا تصویر صفحه SolidWorks خود را برای عیب‌یابی ارسال کنید."
        )
    ),
    val streamingText: String = "",
    val isGenerating: Boolean = false,
    val errorMessage: String? = null,
    val attachedBitmap: Bitmap? = null,
    val prefillPrompt: String = ""
)

class AcademyViewModel(
    private val repository: AcademyRepository,
    private val aiRepository: MentorAiRepository,
    private val currentUserId: String,
    private val initialDisplayName: String
) : ViewModel() {

    val userProfileState: StateFlow<UiState<UserProfile>> = repository.observeUserProfile(currentUserId)
        .map<UserProfile?, UiState<UserProfile>> { profile ->
            UiState.Success(
                profile ?: UserProfile(
                    userId = currentUserId,
                    displayName = initialDisplayName
                )
            )
        }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val rootError = firestoreError ?: error
            Log.w(TAG, "Error observing user profile", rootError)
            emit(UiState.Error(rootError.localizedMessage ?: "خطا در بارگذاری پروفایل کاربر"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = UiState.Loading
        )

    val quizAttemptsState: StateFlow<UiState<List<QuizAttempt>>> = repository.observeQuizAttempts(currentUserId)
        .map<List<QuizAttempt>, UiState<List<QuizAttempt>>> { UiState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val rootError = firestoreError ?: error
            Log.w(TAG, "Error observing quiz attempts", rootError)
            emit(UiState.Error(rootError.localizedMessage ?: "خطا در بارگذاری تاریخچه آزمون‌ها"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = UiState.Loading
        )

    val mentorNotesState: StateFlow<UiState<List<MentorNote>>> = repository.observeMentorNotes(currentUserId)
        .map<List<MentorNote>, UiState<List<MentorNote>>> { UiState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val rootError = firestoreError ?: error
            Log.w(TAG, "Error observing mentor notes", rootError)
            emit(UiState.Error(rootError.localizedMessage ?: "خطا در بارگذاری یادداشت‌های مربی"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = UiState.Loading
        )

    private val _mentorChatState = MutableStateFlow(MentorChatState())
    val mentorChatState: StateFlow<MentorChatState> = _mentorChatState.asStateFlow()

    private val _statusBanner = MutableStateFlow<String?>(null)
    val statusBanner: StateFlow<String?> = _statusBanner.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureUserProfile(currentUserId, initialDisplayName)
                .onFailure { e ->
                    Log.e(TAG, "Failed to initialize profile", e)
                    _statusBanner.value = e.localizedMessage ?: "خطا در همگام‌سازی حساب کاربری"
                }
        }
    }

    fun clearStatusBanner() {
        _statusBanner.value = null
    }

    fun completeLesson(lesson: Lesson) {
        viewModelScope.launch {
            repository.markLessonCompleted(currentUserId, lesson.id, lesson.xpReward)
                .onSuccess {
                    _statusBanner.value = "درس «${lesson.titleFa}» تکمیل شد (+${lesson.xpReward} XP)"
                }
                .onFailure { e ->
                    _statusBanner.value = e.localizedMessage ?: "خطا در ثبت پیشرفت درس"
                }
        }
    }

    fun completeProject(project: PracticalProject) {
        viewModelScope.launch {
            repository.markProjectCompleted(currentUserId, project.id, project.xpReward)
                .onSuccess {
                    _statusBanner.value = "پروژه «${project.titleFa}» ثبت شد (+${project.xpReward} XP)"
                }
                .onFailure { e ->
                    _statusBanner.value = e.localizedMessage ?: "خطا در ثبت پروژه"
                }
        }
    }

    fun toggleBookmark(itemId: String) {
        viewModelScope.launch {
            repository.toggleBookmark(currentUserId, itemId)
                .onFailure { e ->
                    _statusBanner.value = e.localizedMessage ?: "خطا در تغییر نشانک"
                }
        }
    }

    fun updateSwVersion(version: String) {
        viewModelScope.launch {
            repository.updateTargetSwVersion(currentUserId, version)
                .onSuccess {
                    _statusBanner.value = "نسخه مرجع SolidWorks روی $version تنظیم شد."
                }
                .onFailure { e ->
                    _statusBanner.value = e.localizedMessage ?: "خطا در ذخیره نسخه SolidWorks"
                }
        }
    }

    fun recordQuizAttempt(
        categoryId: String,
        categoryTitle: String,
        score: Int,
        correctCount: Int,
        totalQuestions: Int,
        timedMode: Boolean,
        durationSeconds: Int,
        weakTopics: List<String>
    ) {
        viewModelScope.launch {
            repository.recordQuizAttempt(
                userId = currentUserId,
                categoryId = categoryId,
                categoryTitle = categoryTitle,
                score = score,
                correctCount = correctCount,
                totalQuestions = totalQuestions,
                timedMode = timedMode,
                durationSeconds = durationSeconds,
                weakTopics = weakTopics
            ).onSuccess {
                _statusBanner.value = "نتیجه آزمون ($score٪) در پرونده آموزشی شما ثبت شد."
            }.onFailure { e ->
                _statusBanner.value = e.localizedMessage ?: "خطا در ذخیره نمره آزمون"
            }
        }
    }

    fun setMentorPrefill(prompt: String) {
        _mentorChatState.update { it.copy(prefillPrompt = prompt) }
    }

    fun consumeMentorPrefill() {
        _mentorChatState.update { it.copy(prefillPrompt = "") }
    }

    fun attachBitmap(bitmap: Bitmap) {
        _mentorChatState.update { it.copy(attachedBitmap = bitmap, errorMessage = null) }
    }

    fun clearAttachedBitmap() {
        _mentorChatState.update { it.copy(attachedBitmap = null) }
    }

    fun clearMentorError() {
        _mentorChatState.update { it.copy(errorMessage = null) }
    }

    fun sendMentorMessage(rawPrompt: String) {
        val prompt = rawPrompt.trim()
        val state = _mentorChatState.value
        if (state.isGenerating) return
        val attached = state.attachedBitmap
        if (prompt.isBlank() && attached == null) return

        val effectivePrompt = prompt.ifBlank {
            "لطفاً این تصویر از محیط یا قطعه SolidWorks را تحلیل کن و راهنمایی و رفع اشکال بده."
        }

        val userMsg = MentorMessage(
            id = "u_${System.currentTimeMillis()}",
            isUser = true,
            text = effectivePrompt,
            hasImage = attached != null
        )

        val historyPairs = state.messages.drop(1).map { it.isUser to it.text }
        val swVersion = (userProfileState.value as? UiState.Success)?.data?.targetSwVersion ?: "2024"

        _mentorChatState.update {
            it.copy(
                messages = it.messages + userMsg,
                streamingText = "",
                isGenerating = true,
                errorMessage = null,
                attachedBitmap = null
            )
        }

        viewModelScope.launch {
            try {
                var finalAnswer = ""
                aiRepository.streamMentorReply(
                    history = historyPairs,
                    userPrompt = effectivePrompt,
                    attachedBitmap = attached,
                    swVersion = swVersion
                ).collect { partial ->
                    finalAnswer = partial
                    _mentorChatState.update { it.copy(streamingText = partial) }
                }

                val aiMsg = MentorMessage(
                    id = "a_${System.currentTimeMillis()}",
                    isUser = false,
                    text = finalAnswer
                )
                _mentorChatState.update {
                    it.copy(
                        messages = it.messages + aiMsg,
                        streamingText = "",
                        isGenerating = false
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI Mentor timed out", e)
                _mentorChatState.update {
                    it.copy(
                        isGenerating = false,
                        streamingText = "",
                        errorMessage = "زمان پاسخ‌گویی مربی هوشمند به پایان رسید. لطفاً اتصال اینترنت را بررسی و دوباره ارسال کنید."
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI Mentor generation failed", e)
                _mentorChatState.update {
                    it.copy(
                        isGenerating = false,
                        streamingText = "",
                        errorMessage = e.localizedMessage ?: "خطا در ارتباط با مربی هوشمند Gemini"
                    )
                }
            }
        }
    }

    fun saveMentorNote(question: String, answer: String, topic: String) {
        viewModelScope.launch {
            repository.saveMentorNote(currentUserId, question, answer, topic)
                .onSuccess {
                    _statusBanner.value = "پاسخ مربی در یادداشت‌های مهندسی ذخیره شد."
                }
                .onFailure { e ->
                    _statusBanner.value = e.localizedMessage ?: "خطا در ذخیره یادداشت"
                }
        }
    }

    fun deleteMentorNote(noteId: String) {
        viewModelScope.launch {
            repository.deleteMentorNote(currentUserId, noteId)
                .onFailure { e ->
                    _statusBanner.value = e.localizedMessage ?: "خطا در حذف یادداشت"
                }
        }
    }

    fun nextIncompleteLesson(completedIds: List<String>): Lesson {
        return CurriculumLessons.lessons.firstOrNull { it.id !in completedIds }
            ?: CurriculumLessons.lessons.first()
    }

    fun totalLessonsCount(): Int = CurriculumLessons.lessons.size
    fun totalProjectsCount(): Int = CurriculumProjectsAndLibrary.projects.size
}
