package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ActivationHelper
import com.example.data.CurriculumRepository
import com.example.data.ProgressDataStore
import com.example.model.ExamPaper
import com.example.model.UserStudyPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class ExamFilter(val label: String) {
  ALL("Tất cả (25)"),
  NOT_STARTED("Chưa làm"),
  COMPLETED("Đã hoàn thành"),
  READING_WRITING("Đọc & Viết"),
}

data class HomeUiState(
  val exams: List<ExamPaper> = CurriculumRepository.exams,
  val filter: ExamFilter = ExamFilter.ALL,
  val prefs: UserStudyPreferences = UserStudyPreferences(),
) {
  val filteredExams: List<ExamPaper>
    get() =
      when (filter) {
        ExamFilter.ALL -> exams
        ExamFilter.NOT_STARTED ->
          exams.filter { (prefs.progressByExam[it.id]?.attempts ?: 0) == 0 }
        ExamFilter.COMPLETED ->
          exams.filter { (prefs.progressByExam[it.id]?.attempts ?: 0) > 0 }
        ExamFilter.READING_WRITING -> exams.filter { it.hasReading || it.hasWriting }
      }
}

class StudyViewModel(application: Application) : AndroidViewModel(application) {
  private val dataStore = ProgressDataStore(application.applicationContext)
  private val filterFlow = MutableStateFlow(ExamFilter.ALL)

  init {
    viewModelScope.launch { dataStore.ensureDeviceCode() }
  }

  val homeUiState: StateFlow<HomeUiState> =
    combine(filterFlow, dataStore.preferencesFlow) { filter, prefs ->
      HomeUiState(
        exams = CurriculumRepository.exams,
        filter = filter,
        prefs = prefs,
      )
    }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState(),
      )

  fun setFilter(filter: ExamFilter) {
    filterFlow.value = filter
  }

  fun tryActivateCode(input: String): Boolean {
    val deviceCode = homeUiState.value.prefs.deviceCode
    val valid = ActivationHelper.isValidActivationCode(input, deviceCode)
    if (valid) {
      viewModelScope.launch { dataStore.unlockAllExams() }
    }
    return valid
  }

  fun recordExamScore(examId: Int, scoreOutOf10: Float) {
    viewModelScope.launch { dataStore.recordExamResult(examId, scoreOutOf10) }
  }

  fun setSlowSpeechMode(enabled: Boolean) {
    viewModelScope.launch { dataStore.setSlowSpeechMode(enabled) }
  }

  fun resetAllProgress() {
    viewModelScope.launch { dataStore.resetAllProgress() }
  }
}
