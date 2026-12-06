package com.example.data.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

// --- Firestore Persisted Models ---

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val targetSwVersion: String = "2024",
    val xp: Long = 0L,
    val completedLessonIds: List<String> = emptyList(),
    val completedProjectIds: List<String> = emptyList(),
    val bookmarkedItemIds: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class QuizAttempt(
    @DocumentId val id: String = "",
    val userId: String = "",
    val categoryId: String = "",
    val categoryTitle: String = "",
    val score: Long = 0L,
    val correctCount: Long = 0L,
    val totalQuestions: Long = 0L,
    val timedMode: Boolean = false,
    val durationSeconds: Long = 0L,
    val weakTopics: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class MentorNote(
    @DocumentId val id: String = "",
    val userId: String = "",
    val question: String = "",
    val answer: String = "",
    val topic: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

// --- Domain Curriculum Models ---

enum class CourseLevel(val titleFa: String, val titleEn: String, val badgeColorIndex: Int) {
    BASICS("مقدماتی و Sketch", "Basics & Sketch", 0),
    MODELING_3D("مدل‌سازی سه‌بعدی", "3D Part Modeling", 1),
    ADVANCED("مدل‌سازی پیشرفته", "Advanced Surfaces & Sweep", 2),
    ASSEMBLY("مونتاژ و حرکت", "Assembly & Motion", 3),
    DRAWING("نقشه‌کشی و GD&T", "Drawing & Detailing", 4),
    INDUSTRIAL("طراحی صنعتی و ورق‌کاری", "Sheet Metal & Weldments", 5),
    SIMULATION("تحلیل و شبیه‌سازی", "Simulation & FEA", 6)
}

enum class CadModelType(val titleFa: String, val titleEn: String, val fileTag: String) {
    SPUR_GEAR("چرخ‌دنده ساده", "Spur Gear (M2 / Z24)", "SLDPRT"),
    FLANGED_SHAFT("شفت فلنج‌دار", "Flanged Transmission Shaft", "SLDPRT"),
    MACHINED_BLOCK("بلوک ماشین‌کاری با سوراخ", "Extruded & Chamfered Block", "SLDPRT"),
    BALL_BEARING("بلبرینگ شیارعمیق ۶۲۰۵", "Deep Groove Bearing 6205", "SLDASM"),
    HEX_BOLT("پیچ شش‌گوش استاندارد M12", "ISO 4014 Hex Bolt M12", "SLDPRT")
}

data class QuickCheckQuestion(
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class Lesson(
    val id: String,
    val level: CourseLevel,
    val titleFa: String,
    val titleEn: String,
    val durationMinutes: Int,
    val xpReward: Int,
    val summary: String,
    val keyTools: List<String>,
    val steps: List<String>,
    val shortcuts: List<Pair<String, String>>,
    val commonMistakes: List<String>,
    val versionNote: String,
    val quickCheck: QuickCheckQuestion
)

data class PracticalProject(
    val id: String,
    val titleFa: String,
    val titleEn: String,
    val difficulty: String,
    val estimatedMinutes: Int,
    val xpReward: Int,
    val modelType: CadModelType,
    val description: String,
    val toolsUsed: List<String>,
    val designSteps: List<String>,
    val targetFormats: List<String>,
    val drawingSpecs: List<String>,
    val useGearboxCover: Boolean = false,
    val useBlueprintPreview: Boolean = false
)

data class GlossaryTerm(
    val id: String,
    val termEn: String,
    val termFa: String,
    val pronunciationFa: String,
    val category: String,
    val shortcut: String?,
    val usage: String,
    val example: String
)

data class EngineeringTable(
    val id: String,
    val titleFa: String,
    val titleEn: String,
    val subtitle: String,
    val columns: List<String>,
    val rows: List<List<String>>
)

data class QuizQuestion(
    val id: String,
    val categoryId: String,
    val topicTag: String,
    val questionFa: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationFa: String
)

data class QuizCategory(
    val id: String,
    val titleFa: String,
    val titleEn: String,
    val descriptionFa: String,
    val timeLimitSeconds: Int
)
