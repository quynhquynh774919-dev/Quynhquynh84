package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.ExamProgress
import com.example.model.UserStudyPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.studyDataStore: DataStore<Preferences> by preferencesDataStore(name = "tv1_study_prefs")

class ProgressDataStore(private val context: Context) {

  private object Keys {
    val SLOW_SPEECH = booleanPreferencesKey("slow_speech_mode")
    val DEVICE_CODE = stringPreferencesKey("device_code")
    val IS_UNLOCKED = booleanPreferencesKey("is_unlocked")

    fun bestScore(examId: Int) = floatPreferencesKey("exam_${examId}_best_score")

    fun attempts(examId: Int) = intPreferencesKey("exam_${examId}_attempts")
  }

  val preferencesFlow: Flow<UserStudyPreferences> =
    context.studyDataStore.data.map { prefs ->
      val slowSpeech = prefs[Keys.SLOW_SPEECH] ?: true
      val deviceCode = prefs[Keys.DEVICE_CODE].orEmpty()
      val isUnlocked = prefs[Keys.IS_UNLOCKED] ?: false
      val progressMap =
        CurriculumRepository.exams.associate { exam ->
          val best = prefs[Keys.bestScore(exam.id)] ?: 0f
          val attempts = prefs[Keys.attempts(exam.id)] ?: 0
          exam.id to ExamProgress(examId = exam.id, bestScore = best, attempts = attempts)
        }
      UserStudyPreferences(
        slowSpeechMode = slowSpeech,
        deviceCode = deviceCode,
        isUnlocked = isUnlocked,
        progressByExam = progressMap,
      )
    }

  suspend fun ensureDeviceCode() {
    context.studyDataStore.edit { prefs ->
      val current = prefs[Keys.DEVICE_CODE]
      if (current.isNullOrBlank()) {
        prefs[Keys.DEVICE_CODE] = ActivationHelper.generateDeviceCode()
      }
    }
  }

  suspend fun unlockAllExams() {
    context.studyDataStore.edit { prefs ->
      prefs[Keys.IS_UNLOCKED] = true
    }
  }

  suspend fun recordExamResult(examId: Int, scoreOutOf10: Float) {
    val clamped = scoreOutOf10.coerceIn(0f, 10f)
    context.studyDataStore.edit { prefs ->
      val prevBest = prefs[Keys.bestScore(examId)] ?: 0f
      val prevAttempts = prefs[Keys.attempts(examId)] ?: 0
      prefs[Keys.bestScore(examId)] = maxOf(prevBest, clamped)
      prefs[Keys.attempts(examId)] = prevAttempts + 1
    }
  }

  suspend fun setSlowSpeechMode(enabled: Boolean) {
    context.studyDataStore.edit { prefs -> prefs[Keys.SLOW_SPEECH] = enabled }
  }

  suspend fun resetAllProgress() {
    context.studyDataStore.edit { prefs ->
      val slow = prefs[Keys.SLOW_SPEECH] ?: true
      val deviceCode = prefs[Keys.DEVICE_CODE]
      val unlocked = prefs[Keys.IS_UNLOCKED] ?: false
      prefs.clear()
      prefs[Keys.SLOW_SPEECH] = slow
      if (!deviceCode.isNullOrBlank()) {
        prefs[Keys.DEVICE_CODE] = deviceCode
      }
      prefs[Keys.IS_UNLOCKED] = unlocked
    }
  }
}
