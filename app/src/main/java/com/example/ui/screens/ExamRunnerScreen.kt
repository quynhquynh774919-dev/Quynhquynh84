package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.audio.VietnameseSpeaker
import com.example.data.CurriculumRepository
import com.example.model.ExamPaper
import com.example.model.ExamSection
import com.example.ui.components.FillBlankSectionView
import com.example.ui.components.MatchPictureSectionView
import com.example.ui.components.MatchTextSectionView
import com.example.ui.components.ReadingSectionView
import com.example.ui.components.WritingSectionView
import com.example.ui.theme.GoldStar
import com.example.ui.theme.LeafSecondary
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExamRunnerScreen(
  examId: Int,
  speaker: VietnameseSpeaker,
  onSaveScore: (Int, Float) -> Unit,
  onNavigateBack: () -> Unit,
) {
  val exam: ExamPaper = remember(examId) { CurriculumRepository.getExamById(examId) ?: CurriculumRepository.exams.first() }
  var currentSectionIndex by remember(examId) { mutableIntStateOf(0) }
  var isChecked by remember(examId) { mutableStateOf(false) }
  var submittedScore by remember(examId) { mutableStateOf<Float?>(null) }

  val fillBlankAnswers = remember(examId) { mutableStateMapOf<String, String>() }
  val matchLinksBySection = remember(examId) { mutableStateMapOf<String, Map<String, String>>() }
  val readingCheckedItems = remember(examId) { mutableStateOf(emptySet<String>()) }

  BackHandler(onBack = onNavigateBack)

  val sections = exam.sections
  val currentSection = sections[currentSectionIndex]

  fun computeScoreOutOf10(): Float {
    var earned = 0
    var total = 0
    sections.forEach { sec ->
      when (sec) {
        is ExamSection.FillBlank -> {
          total += sec.items.size
          earned += sec.items.count { fillBlankAnswers[it.id] == it.correctAnswer }
        }
        is ExamSection.MatchText -> {
          val links = matchLinksBySection[sec.id].orEmpty()
          total += sec.pairs.size
          earned += sec.pairs.count { links[it.id] == it.id }
        }
        is ExamSection.MatchPicture -> {
          val links = matchLinksBySection[sec.id].orEmpty()
          total += sec.pairs.size
          earned += sec.pairs.count { links[it.id] == it.id }
        }
        is ExamSection.Reading -> {
          val items = sec.content.rhymes + sec.content.words + sec.content.sentences
          total += items.size
          earned += items.count { readingCheckedItems.value.contains(it) }
        }
        is ExamSection.Writing -> {
          // Writing practice counts as completed engagement
          total += 2
          earned += 2
        }
      }
    }
    if (total == 0) return 10f
    val raw = (earned.toFloat() / total.toFloat()) * 10f
    return (Math.round(raw * 10f) / 10f)
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Column {
            Text(text = "${exam.title} • Học kì 1", style = MaterialTheme.typography.titleLarge)
            Text(
              text = "Phần ${currentSectionIndex + 1} / ${sections.size}",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        },
        navigationIcon = {
          IconButton(
            onClick = onNavigateBack,
            modifier = Modifier.testTag("exam_back_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
              contentDescription = "Quay lại danh sách đề",
            )
          }
        },
        actions = {
          IconButton(
            onClick = { speaker.speak("${currentSection.title}. ${currentSection.instruction}") },
            modifier = Modifier.testTag("exam_speak_instruction"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
              contentDescription = "Nghe hướng dẫn làm bài",
            )
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
      )
    },
    bottomBar = {
      Surface(
        tonalElevation = 3.dp,
        shadowElevation = 6.dp,
        color = MaterialTheme.colorScheme.surface,
      ) {
        Row(
          modifier =
            Modifier
              .fillMaxWidth()
              .navigationBarsPadding()
              .padding(horizontal = 16.dp, vertical = 12.dp),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          OutlinedButton(
            onClick = { if (currentSectionIndex > 0) currentSectionIndex-- },
            enabled = currentSectionIndex > 0,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("prev_section_button"),
          ) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text("Trước")
          }

          if (currentSectionIndex < sections.lastIndex) {
            Button(
              onClick = { currentSectionIndex++ },
              shape = RoundedCornerShape(14.dp),
              modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("next_section_button"),
            ) {
              Text("Phần tiếp theo")
              Spacer(modifier = Modifier.width(6.dp))
              Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
            }
          } else if (!isChecked) {
            Button(
              onClick = {
                val score = computeScoreOutOf10()
                isChecked = true
                submittedScore = score
                onSaveScore(exam.id, score)
              },
              shape = RoundedCornerShape(14.dp),
              colors = ButtonDefaults.buttonColors(containerColor = LeafSecondary),
              modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("submit_exam_button"),
            ) {
              Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
              Spacer(modifier = Modifier.width(6.dp))
              Text("Chấm điểm bài thi")
            }
          } else {
            Button(
              onClick = {
                fillBlankAnswers.clear()
                matchLinksBySection.clear()
                readingCheckedItems.value = emptySet()
                isChecked = false
                submittedScore = null
                currentSectionIndex = 0
              },
              shape = RoundedCornerShape(14.dp),
              modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("retry_exam_button"),
            ) {
              Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
              Spacer(modifier = Modifier.width(6.dp))
              Text("Làm lại đề này")
            }
          }
        }
      }
    },
    contentWindowInsets = WindowInsets(0, 0, 0, 0),
  ) { innerPadding ->
    Box(
      modifier = Modifier.fillMaxSize().padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      Column(
        modifier =
          Modifier
            .widthIn(max = 800.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        LinearProgressIndicator(
          progress = { (currentSectionIndex + 1).toFloat() / sections.size.toFloat() },
          modifier = Modifier.fillMaxWidth().height(8.dp),
        )

        // Section selector tabs
        Row(
          modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          sections.forEachIndexed { idx, _ ->
            FilterChip(
              selected = currentSectionIndex == idx,
              onClick = { currentSectionIndex = idx },
              label = { Text("Phần ${idx + 1}") },
              modifier = Modifier.defaultMinSize(minHeight = 48.dp),
            )
          }
        }

        // Result summary banner after submission
        submittedScore?.let { score ->
          ExamScoreResultCard(scoreOutOf10 = score, onSpeak = { speaker.speak(it) })
        }

        // Section instruction header
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = MaterialTheme.colorScheme.surfaceVariant,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
              text = currentSection.title,
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.primary,
            )
            Text(
              text = currentSection.instruction,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        // Section interactive content
        when (currentSection) {
          is ExamSection.FillBlank -> {
            FillBlankSectionView(
              section = currentSection,
              answers = fillBlankAnswers,
              isChecked = isChecked,
              onSelectAnswer = { id, value -> fillBlankAnswers[id] = value },
              onSpeak = { speaker.speak(it) },
            )
          }
          is ExamSection.MatchText -> {
            MatchTextSectionView(
              section = currentSection,
              userLinks = matchLinksBySection[currentSection.id].orEmpty(),
              isChecked = isChecked,
              onSetLink = { leftId, rightId ->
                val current = matchLinksBySection[currentSection.id].orEmpty().toMutableMap()
                if (rightId == null) {
                  current.remove(leftId)
                } else {
                  current.entries.removeIf { it.value == rightId }
                  current[leftId] = rightId
                }
                matchLinksBySection[currentSection.id] = current
              },
              onSpeak = { speaker.speak(it) },
            )
          }
          is ExamSection.MatchPicture -> {
            MatchPictureSectionView(
              section = currentSection,
              userLinks = matchLinksBySection[currentSection.id].orEmpty(),
              isChecked = isChecked,
              onSetLink = { leftId, rightId ->
                val current = matchLinksBySection[currentSection.id].orEmpty().toMutableMap()
                if (rightId == null) {
                  current.remove(leftId)
                } else {
                  current.entries.removeIf { it.value == rightId }
                  current[leftId] = rightId
                }
                matchLinksBySection[currentSection.id] = current
              },
              onSpeak = { speaker.speak(it) },
            )
          }
          is ExamSection.Reading -> {
            ReadingSectionView(
              content = currentSection.content,
              checkedItems = readingCheckedItems.value,
              onToggleChecked = { item ->
                val updated = readingCheckedItems.value.toMutableSet()
                if (!updated.add(item)) updated.remove(item)
                readingCheckedItems.value = updated
              },
              onSpeak = { speaker.speak(it) },
            )
          }
          is ExamSection.Writing -> {
            WritingSectionView(
              content = currentSection.content,
              onSpeak = { speaker.speak(it) },
            )
          }
        }

        Spacer(modifier = Modifier.height(12.dp))
      }
    }
  }
}

@Composable
private fun ExamScoreResultCard(
  scoreOutOf10: Float,
  onSpeak: (String) -> Unit,
) {
  val stars =
    when {
      scoreOutOf10 >= 8.5f -> 3
      scoreOutOf10 >= 6.5f -> 2
      else -> 1
    }
  val praise =
    when (stars) {
      3 -> "Xuất sắc! Bé làm bài rất giỏi!"
      2 -> "Khá lắm! Bé xem lại các câu chưa đúng nhé!"
      else -> "Cố gắng thêm nhé! Bé bấm vào từng phần để xem đáp án đúng."
    }

  Card(
    shape = RoundedCornerShape(22.dp),
    colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF3C7)),
    border = BorderStroke(1.5.dp, GoldStar),
    modifier = Modifier.fillMaxWidth().testTag("exam_result_card"),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(16.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
          repeat(3) { idx ->
            Icon(
              imageVector = Icons.Rounded.Star,
              contentDescription = null,
              tint = if (idx < stars) GoldStar else Color(0xFFD1D5DB),
              modifier = Modifier.size(24.dp),
            )
          }
        }
        Text(
          text = "Điểm số: ${String.format(Locale.US, "%.1f", scoreOutOf10)} / 10",
          style = MaterialTheme.typography.headlineSmall,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF78350F),
        )
        Text(
          text = praise,
          style = MaterialTheme.typography.bodyMedium,
          color = Color(0xFF92400E),
        )
      }
      IconButton(onClick = { onSpeak("Bé đạt ${scoreOutOf10.toInt()} điểm. $praise") }) {
        Icon(
          imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
          contentDescription = "Nghe nhận xét",
          tint = Color(0xFF92400E),
        )
      }
    }
  }
}
