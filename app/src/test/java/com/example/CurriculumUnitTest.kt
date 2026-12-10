package com.example

import com.example.data.ActivationHelper
import com.example.data.CurriculumRepository
import com.example.model.ExamProgress
import com.example.model.ExamSection
import com.example.model.UserStudyPreferences
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CurriculumUnitTest {

  @Test
  fun all25ExamsArePresentAndValid() {
    assertEquals(25, CurriculumRepository.exams.size)
    CurriculumRepository.exams.forEachIndexed { index, exam ->
      assertEquals(index + 1, exam.id)
      assertTrue("${exam.title} must have at least 1 section", exam.sections.isNotEmpty())
      exam.sections.forEach { section ->
        when (section) {
          is ExamSection.FillBlank -> {
            assertTrue(section.items.isNotEmpty())
            section.items.forEach { item ->
              assertTrue(
                "Choices for ${item.fullWord} must contain correct answer ${item.correctAnswer}",
                item.choices.contains(item.correctAnswer),
              )
            }
          }
          is ExamSection.MatchText -> assertTrue(section.pairs.isNotEmpty())
          is ExamSection.MatchPicture -> assertTrue(section.pairs.isNotEmpty())
          is ExamSection.Reading -> {
            assertTrue(section.content.rhymes.isNotEmpty())
            assertTrue(section.content.words.isNotEmpty())
            assertTrue(section.content.sentences.isNotEmpty())
          }
          is ExamSection.Writing -> {
            assertTrue(section.content.words.isNotEmpty())
            assertTrue(section.content.lines.isNotEmpty())
          }
        }
      }
    }
  }

  @Test
  fun studyPreferencesComputesStarsAverageAndUnlockRules() {
    val lockedPrefs =
      UserStudyPreferences(
        slowSpeechMode = true,
        deviceCode = "ab12cd",
        isUnlocked = false,
        progressByExam =
          mapOf(
            1 to ExamProgress(1, 9.5f, 1),
            2 to ExamProgress(2, 7.5f, 2),
            3 to ExamProgress(3, 0f, 0),
          ),
      )
    assertEquals(2, lockedPrefs.completedCount)
    assertEquals(8.5f, lockedPrefs.averageScore, 0.01f)
    assertEquals(5, lockedPrefs.totalStars)
    assertTrue(lockedPrefs.isExamUnlocked(1))
    assertTrue(lockedPrefs.isExamUnlocked(2))
    assertTrue(lockedPrefs.isExamUnlocked(3))
    assertFalse(lockedPrefs.isExamUnlocked(4))
    assertFalse(lockedPrefs.isExamUnlocked(25))

    val unlockedPrefs = lockedPrefs.copy(isUnlocked = true)
    assertTrue(unlockedPrefs.isExamUnlocked(1))
    assertTrue(unlockedPrefs.isExamUnlocked(4))
    assertTrue(unlockedPrefs.isExamUnlocked(25))
  }

  @Test
  fun activationCodeAndVietQrRulesMatchSpecification() {
    val generated = ActivationHelper.generateDeviceCode()
    assertEquals(6, generated.length)
    assertTrue(generated.all { it in 'a'..'z' || it in '0'..'9' })

    assertEquals("DC21BA", ActivationHelper.expectedActivationCode("ab12cd"))
    assertTrue(ActivationHelper.isValidActivationCode("DC21BA", "ab12cd"))
    assertTrue(ActivationHelper.isValidActivationCode("dc21ba", "ab12cd"))
    assertTrue(ActivationHelper.isValidActivationCode("TEST01", "ab12cd"))
    assertTrue(ActivationHelper.isValidActivationCode("TEST02", "ab12cd"))
    assertFalse(ActivationHelper.isValidActivationCode("WRONG1", "ab12cd"))
    assertFalse(ActivationHelper.isValidActivationCode("", "ab12cd"))

    val url = ActivationHelper.buildVietQrUrl("ab12cd")
    assertEquals(
      "https://img.vietqr.io/image/SHB-0775772928-compact2.png?amount=15000&addInfo=ab12cd&accountName=VU%20NHU%20NGOC%20QUYNH",
      url,
    )
  }
}
