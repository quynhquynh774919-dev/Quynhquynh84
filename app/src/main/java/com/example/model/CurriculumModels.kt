package com.example.model

enum class IllustrationKey {
  CON_TRAN,
  QUA_CHUONG,
  CON_TEM,
  CHUM_NHAN,
  CAI_XENG,
  NHA_RONG,
  BAN_THAN,
  ONG,
  BUOM,
  CHIM,
  CA_CANH,
  MAY_CAY,
  MAY_NO,
  MAY_KHAU,
  MAY_TINH,
  CHAY,
  BAY,
  DI_BO,
  DI_XE,
  HO,
  BAO,
  GAU,
  HUOU,
  NAI,
  VOI,
  CAI_DIEU,
  CAY_DAN,
  DONG_HO,
  NGUA_VAN,
  POS_TOP_LEFT,
  POS_TOP_RIGHT,
  POS_BOTTOM_LEFT,
  POS_BOTTOM_RIGHT,
  DEN_DIEN,
  CHUON_CHUON,
  CON_TOM,
  GIO,
  MAY,
  MUA,
  BAO_TO,
  LU_LUT,
  LA_SEN,
  BANH_TET,
  SUNG_HUOU,
  CHUOT_NHAT,
  RUA_MAT,
  TRONG_CHIENG,
  NGON_UT,
  EM_UT,
  SAU_ROT,
  CON_SOC,
  CUON_SACH,
  TO_LICH,
  BUT_CHI,
  SOUND_U_U,
  SOUND_VO_VO,
  SOUND_VU_VU,
  SOUND_RO_RO,
  SOUND_TU_TU,
}

data class FillBlankItem(
  val id: String,
  val prefix: String,
  val suffix: String,
  val correctAnswer: String,
  val fullWord: String,
  val choices: List<String>,
  val illustration: IllustrationKey? = null,
)

data class MatchTextPair(
  val id: String,
  val leftText: String,
  val rightText: String,
)

data class MatchPicturePair(
  val id: String,
  val label: String,
  val illustration: IllustrationKey,
)

data class ReadingContent(
  val rhymes: List<String>,
  val words: List<String>,
  val sentences: List<String>,
)

data class WritingContent(
  val rhymes: List<String>,
  val words: List<String>,
  val lines: List<String>,
)

sealed interface ExamSection {
  val id: String
  val title: String
  val instruction: String

  data class FillBlank(
    override val id: String,
    override val title: String,
    override val instruction: String,
    val items: List<FillBlankItem>,
  ) : ExamSection

  data class MatchText(
    override val id: String,
    override val title: String,
    override val instruction: String,
    val pairs: List<MatchTextPair>,
  ) : ExamSection

  data class MatchPicture(
    override val id: String,
    override val title: String,
    override val instruction: String,
    val pairs: List<MatchPicturePair>,
  ) : ExamSection

  data class Reading(
    override val id: String,
    override val title: String,
    override val instruction: String,
    val content: ReadingContent,
  ) : ExamSection

  data class Writing(
    override val id: String,
    override val title: String,
    override val instruction: String,
    val content: WritingContent,
  ) : ExamSection
}

enum class PracticeSkill {
  FILL_BLANK,
  MATCH_TEXT,
  MATCH_PICTURE,
  READING,
  WRITING,
}

data class ExamPaper(
  val id: Int,
  val title: String,
  val subtitle: String,
  val focusRhymes: List<String>,
  val sections: List<ExamSection>,
) {
  val hasReading: Boolean
    get() = sections.any { it is ExamSection.Reading }

  val hasWriting: Boolean
    get() = sections.any { it is ExamSection.Writing }

  val skills: Set<PracticeSkill>
    get() =
      sections
        .map {
          when (it) {
            is ExamSection.FillBlank -> PracticeSkill.FILL_BLANK
            is ExamSection.MatchText -> PracticeSkill.MATCH_TEXT
            is ExamSection.MatchPicture -> PracticeSkill.MATCH_PICTURE
            is ExamSection.Reading -> PracticeSkill.READING
            is ExamSection.Writing -> PracticeSkill.WRITING
          }
        }
        .toSet()
}

data class RhymeFamily(
  val rhyme: String,
  val groupTitle: String,
  val sampleWords: List<String>,
)

data class ExamProgress(
  val examId: Int,
  val bestScore: Float,
  val attempts: Int,
)

data class UserStudyPreferences(
  val slowSpeechMode: Boolean = true,
  val deviceCode: String = "",
  val isUnlocked: Boolean = false,
  val progressByExam: Map<Int, ExamProgress> = emptyMap(),
) {
  fun isExamUnlocked(examId: Int): Boolean = examId in 1..3 || isUnlocked

  val completedCount: Int
    get() = progressByExam.values.count { it.attempts > 0 }

  val averageScore: Float
    get() {
      val attempted = progressByExam.values.filter { it.attempts > 0 }
      if (attempted.isEmpty()) return 0f
      return attempted.map { it.bestScore }.average().toFloat()
    }

  val totalStars: Int
    get() =
      progressByExam.values.sumOf { p ->
        when {
          p.attempts == 0 -> 0
          p.bestScore >= 8.5f -> 3
          p.bestScore >= 6.5f -> 2
          else -> 1
        }
      }
}
