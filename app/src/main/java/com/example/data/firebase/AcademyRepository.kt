package com.example.data.firebase

import com.example.data.model.MentorNote
import com.example.data.model.QuizAttempt
import com.example.data.model.UserProfile
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class AcademyRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("کاربر باید با حساب Google وارد شده باشد.")
    }

    fun observeUserProfile(userId: String): Flow<UserProfile?> = flow {
        val uid = requireUserId()
        check(uid == userId) { "کاربر فعال تغییر کرده است." }
        val docPath = "users/$userId"
        emitAll(
            db.collection("users").document(userId)
                .snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) {
                        snapshot.toObject(
                            UserProfile::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    } else {
                        null
                    }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.GET, docPath)
                    }
                    throw error
                }
        )
    }

    suspend fun ensureUserProfile(userId: String, displayName: String): Result<Unit> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "شناسه کاربر معتبر نیست." }
            val docRef = db.collection("users").document(userId)
            val existing = docRef.get().await()
            if (!existing.exists()) {
                val safeName = displayName.trim().ifBlank { "مهندس طراح" }.take(80)
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "targetSwVersion" to "2024",
                    "xp" to 0L,
                    "completedLessonIds" to emptyList<String>(),
                    "completedProjectIds" to emptyList<String>(),
                    "bookmarkedItemIds" to emptyList<String>(),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun markLessonCompleted(userId: String, lessonId: String, xpEarned: Int): Result<Unit> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "کاربر معتبر نیست." }
            require(lessonId.isNotBlank() && lessonId.length <= 128)
            val docRef = db.collection("users").document(userId)
            val snap = docRef.get().await()
            val currentList = (snap.get("completedLessonIds") as? List<*>)
                ?.filterIsInstance<String>()
                ?.toMutableList() ?: mutableListOf()
            if (!currentList.contains(lessonId) && currentList.size < 200) {
                currentList.add(lessonId)
                val currentXp = snap.getLong("xp") ?: 0L
                val newXp = (currentXp + xpEarned.toLong()).coerceAtMost(1_000_000L)
                docRef.update(
                    mapOf(
                        "completedLessonIds" to currentList,
                        "xp" to newXp,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun markProjectCompleted(userId: String, projectId: String, xpEarned: Int): Result<Unit> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "کاربر معتبر نیست." }
            require(projectId.isNotBlank() && projectId.length <= 128)
            val docRef = db.collection("users").document(userId)
            val snap = docRef.get().await()
            val currentList = (snap.get("completedProjectIds") as? List<*>)
                ?.filterIsInstance<String>()
                ?.toMutableList() ?: mutableListOf()
            if (!currentList.contains(projectId) && currentList.size < 100) {
                currentList.add(projectId)
                val currentXp = snap.getLong("xp") ?: 0L
                val newXp = (currentXp + xpEarned.toLong()).coerceAtMost(1_000_000L)
                docRef.update(
                    mapOf(
                        "completedProjectIds" to currentList,
                        "xp" to newXp,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleBookmark(userId: String, itemId: String): Result<Unit> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "کاربر معتبر نیست." }
            require(itemId.isNotBlank() && itemId.length <= 128)
            val docRef = db.collection("users").document(userId)
            val snap = docRef.get().await()
            val currentList = (snap.get("bookmarkedItemIds") as? List<*>)
                ?.filterIsInstance<String>()
                ?.toMutableList() ?: mutableListOf()
            if (currentList.contains(itemId)) {
                currentList.remove(itemId)
            } else if (currentList.size < 200) {
                currentList.add(itemId)
            }
            docRef.update(
                mapOf(
                    "bookmarkedItemIds" to currentList,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateTargetSwVersion(userId: String, version: String): Result<Unit> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "کاربر معتبر نیست." }
            require(version in setOf("2020", "2021", "2022", "2023", "2024", "2025"))
            db.collection("users").document(userId).update(
                mapOf(
                    "targetSwVersion" to version,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    fun observeQuizAttempts(userId: String): Flow<List<QuizAttempt>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "کاربر فعال تغییر کرده است." }
        val path = "users/$userId/quizAttempts"
        emitAll(
            db.collection("users").document(userId).collection("quizAttempts")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        QuizAttempt::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun recordQuizAttempt(
        userId: String,
        categoryId: String,
        categoryTitle: String,
        score: Int,
        correctCount: Int,
        totalQuestions: Int,
        timedMode: Boolean,
        durationSeconds: Int,
        weakTopics: List<String>
    ): Result<Unit> {
        var docPath = "users/$userId/quizAttempts"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "کاربر معتبر نیست." }
            val safeScore = score.coerceIn(0, 100)
            val safeTotal = totalQuestions.coerceIn(1, 50)
            val safeCorrect = correctCount.coerceIn(0, safeTotal)
            val safeDuration = durationSeconds.coerceIn(0, 3600)
            val safeWeak = weakTopics.distinct().take(20).map { it.take(128) }

            val docRef = db.collection("users").document(userId)
                .collection("quizAttempts").document()
            docPath = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "categoryId" to categoryId.take(64),
                "categoryTitle" to categoryTitle.take(100),
                "score" to safeScore.toLong(),
                "correctCount" to safeCorrect.toLong(),
                "totalQuestions" to safeTotal.toLong(),
                "timedMode" to timedMode,
                "durationSeconds" to safeDuration.toLong(),
                "weakTopics" to safeWeak,
                "createdAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()

            // Award XP for quiz completion
            val userRef = db.collection("users").document(userId)
            val snap = userRef.get().await()
            if (snap.exists()) {
                val currentXp = snap.getLong("xp") ?: 0L
                val bonusXp = (safeCorrect * 15L) + if (safeScore >= 80) 25L else 0L
                userRef.update(
                    mapOf(
                        "xp" to (currentXp + bonusXp).coerceAtMost(1_000_000L),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    fun observeMentorNotes(userId: String): Flow<List<MentorNote>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "کاربر فعال تغییر کرده است." }
        val path = "users/$userId/mentorNotes"
        emitAll(
            db.collection("users").document(userId).collection("mentorNotes")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        MentorNote::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun saveMentorNote(
        userId: String,
        question: String,
        answer: String,
        topic: String
    ): Result<Unit> {
        var docPath = "users/$userId/mentorNotes"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "کاربر معتبر نیست." }
            val safeQ = question.trim().ifBlank { "پرسش فنی" }.take(500)
            val safeA = answer.trim().take(4000)
            require(safeA.isNotEmpty()) { "پاسخ خالی قابل ذخیره نیست." }
            val safeTopic = topic.trim().ifBlank { "SolidWorks AI" }.take(80)

            val docRef = db.collection("users").document(userId)
                .collection("mentorNotes").document()
            docPath = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "question" to safeQ,
                "answer" to safeA,
                "topic" to safeTopic,
                "createdAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteMentorNote(userId: String, noteId: String): Result<Unit> {
        val docPath = "users/$userId/mentorNotes/$noteId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "کاربر معتبر نیست." }
            require(noteId.isNotBlank())
            db.collection("users").document(userId)
                .collection("mentorNotes").document(noteId)
                .delete()
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }
}
