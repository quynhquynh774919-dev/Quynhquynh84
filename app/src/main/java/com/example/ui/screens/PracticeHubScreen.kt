package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.ImageSearch
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Spellcheck
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.audio.VietnameseSpeaker
import com.example.data.CurriculumRepository
import com.example.model.PracticeSkill
import com.example.ui.components.FillBlankItemCard
import com.example.ui.components.MatchPictureSectionView
import com.example.ui.components.MatchTextSectionView
import com.example.ui.components.ReadingSectionView
import com.example.ui.components.WritingSectionView

private data class SkillCardSpec(
  val skill: PracticeSkill,
  val title: String,
  val description: String,
  val countLabel: String,
  val icon: ImageVector,
  val containerColor: Color,
  val contentColor: Color,
)

@Composable
fun PracticeHubScreen(
  isUnlocked: Boolean,
  onOpenSkill: (PracticeSkill) -> Unit,
  onOpenActivationModal: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val specs =
    listOf(
      SkillCardSpec(
        skill = PracticeSkill.FILL_BLANK,
        title = "Điền vần vào vở ô ly",
        description = "Luyện điền vần at, oat, ip, iêp, om, ân, ia, uôi… kèm hình minh họa & phát âm.",
        countLabel = "${CurriculumRepository.allFillBlankItems.size} câu từ vựng",
        icon = Icons.Rounded.Spellcheck,
        containerColor = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
      ),
      SkillCardSpec(
        skill = PracticeSkill.MATCH_TEXT,
        title = "Nối ô chữ thông minh",
        description = "Ghép hai vế thành câu văn hoàn chỉnh và mượt mà từ Đề 1 đến Đề 25.",
        countLabel = "${CurriculumRepository.allTextMatchSections.size} bài nối câu",
        icon = Icons.Rounded.Extension,
        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
        contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
      ),
      SkillCardSpec(
        skill = PracticeSkill.MATCH_PICTURE,
        title = "Nối chữ với hình vẽ",
        description = "Nhận biết con vật, đồ vật, thời tiết, hoạt động và âm thanh quen thuộc.",
        countLabel = "${CurriculumRepository.allPictureMatchSections.size} bài nối hình",
        icon = Icons.Rounded.ImageSearch,
        containerColor = Color(0xFFFCE7F3),
        contentColor = Color(0xFF9D174D),
      ),
      SkillCardSpec(
        skill = PracticeSkill.READING,
        title = "Luyện đọc thành tiếng",
        description = "Nghe giọng đọc mẫu và tự đánh dấu đọc to vần, từ ngữ, câu văn (Đề 11–14).",
        countLabel = "${CurriculumRepository.allReadingSections.size} bài kiểm tra đọc",
        icon = Icons.AutoMirrored.Rounded.MenuBook,
        containerColor = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
      ),
      SkillCardSpec(
        skill = PracticeSkill.WRITING,
        title = "Bảng tập viết vở ô ly",
        description = "Tập tô và viết tự do bằng ngón tay trên dòng kẻ 4 ô ly chuẩn tiểu học.",
        countLabel = "${CurriculumRepository.allWritingSections.size} bài tập viết",
        icon = Icons.Rounded.Brush,
        containerColor = Color(0xFFEDE9FE),
        contentColor = Color(0xFF5B21B6),
      ),
    )

  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 840.dp).fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      item {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text = "Luyện tập theo dạng bài",
            style = MaterialTheme.typography.headlineMedium,
          )
          Text(
            text = "Chọn kỹ năng bé muốn rèn luyện thêm từ bộ 25 đề Học kì 1.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      if (!isUnlocked) {
        item {
          Card(
            onClick = onOpenActivationModal,
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(14.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Lock,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
              )
              Text(
                text = "Đang dùng thử miễn phí Đề 1–3. Chạm để mở khóa trọn bộ 25 đề (15.000đ).",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.weight(1f),
              )
            }
          }
        }
      }

      items(specs, key = { it.skill.name }) { spec ->
        val lockedSkill = !isUnlocked && (spec.skill == PracticeSkill.READING || spec.skill == PracticeSkill.WRITING)
        Card(
          onClick = { if (lockedSkill) onOpenActivationModal() else onOpenSkill(spec.skill) },
          shape = RoundedCornerShape(22.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier.fillMaxWidth().testTag("practice_skill_${spec.skill.name}"),
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = spec.containerColor,
              modifier = Modifier.size(56.dp),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = spec.icon,
                  contentDescription = null,
                  tint = spec.contentColor,
                  modifier = Modifier.size(28.dp),
                )
              }
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Text(text = spec.title, style = MaterialTheme.typography.titleMedium)
              Text(
                text = spec.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Text(
                text = spec.countLabel,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
              )
            }
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
              contentDescription = "Mở ${spec.title}",
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SkillPracticeScreen(
  skill: PracticeSkill,
  isUnlocked: Boolean,
  speaker: VietnameseSpeaker,
  onNavigateBack: () -> Unit,
) {
  BackHandler(onBack = onNavigateBack)

  val title =
    when (skill) {
      PracticeSkill.FILL_BLANK -> "Luyện điền vần ô ly"
      PracticeSkill.MATCH_TEXT -> "Luyện nối ô chữ"
      PracticeSkill.MATCH_PICTURE -> "Luyện nối chữ với hình"
      PracticeSkill.READING -> "Luyện đọc thành tiếng"
      PracticeSkill.WRITING -> "Tập viết vở ô ly"
    }

  val totalSets =
    when (skill) {
      PracticeSkill.FILL_BLANK -> if (isUnlocked) CurriculumRepository.allFillBlankItems.size else 12
      PracticeSkill.MATCH_TEXT -> if (isUnlocked) CurriculumRepository.allTextMatchSections.size else 5
      PracticeSkill.MATCH_PICTURE -> if (isUnlocked) CurriculumRepository.allPictureMatchSections.size else 3
      PracticeSkill.READING -> CurriculumRepository.allReadingSections.size
      PracticeSkill.WRITING -> CurriculumRepository.allWritingSections.size
    }

  var index by remember(skill) { mutableIntStateOf(0) }
  var isChecked by remember(skill, index) { mutableStateOf(false) }
  var selectedFillBlank by remember(skill, index) { mutableStateOf<String?>(null) }
  val matchLinks = remember(skill, index) { mutableStateMapOf<String, String>() }
  val readChecked = remember(skill, index) { mutableStateOf(emptySet<String>()) }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Column {
            Text(title, style = MaterialTheme.typography.titleLarge)
            Text(
              text = "Bài ${index + 1} / $totalSets",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        },
        navigationIcon = {
          IconButton(onClick = onNavigateBack, modifier = Modifier.testTag("skill_back_button")) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Quay lại")
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
      )
    },
    bottomBar = {
      Surface(tonalElevation = 3.dp, color = MaterialTheme.colorScheme.surface) {
        Row(
          modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 16.dp, vertical = 12.dp),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          OutlinedButton(
            onClick = { if (index > 0) index-- },
            enabled = index > 0,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.defaultMinSize(minHeight = 48.dp),
          ) {
            Text("Bài trước")
          }

          if (skill != PracticeSkill.READING && skill != PracticeSkill.WRITING && !isChecked) {
            Button(
              onClick = { isChecked = true },
              shape = RoundedCornerShape(14.dp),
              modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("skill_check_button"),
            ) {
              Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
              Spacer(modifier = Modifier.width(6.dp))
              Text("Kiểm tra")
            }
          } else {
            Button(
              onClick = { if (index < totalSets - 1) index++ else index = 0 },
              shape = RoundedCornerShape(14.dp),
              modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("skill_next_button"),
            ) {
              Text(if (index < totalSets - 1) "Bài tiếp theo" else "Quay lại bài 1")
              Spacer(modifier = Modifier.width(6.dp))
              Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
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
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        when (skill) {
          PracticeSkill.FILL_BLANK -> {
            val item = CurriculumRepository.allFillBlankItems[index]
            FillBlankItemCard(
              index = index + 1,
              item = item,
              selected = selectedFillBlank,
              isChecked = isChecked,
              onSelect = { selectedFillBlank = it },
              onSpeak = { speaker.speak(item.fullWord) },
            )
          }
          PracticeSkill.MATCH_TEXT -> {
            val section = CurriculumRepository.allTextMatchSections[index]
            Text(text = section.title, style = MaterialTheme.typography.titleMedium)
            MatchTextSectionView(
              section = section,
              userLinks = matchLinks,
              isChecked = isChecked,
              onSetLink = { left, right ->
                if (right == null) matchLinks.remove(left)
                else {
                  matchLinks.entries.removeIf { it.value == right }
                  matchLinks[left] = right
                }
              },
              onSpeak = { speaker.speak(it) },
            )
          }
          PracticeSkill.MATCH_PICTURE -> {
            val section = CurriculumRepository.allPictureMatchSections[index]
            Text(text = section.title, style = MaterialTheme.typography.titleMedium)
            MatchPictureSectionView(
              section = section,
              userLinks = matchLinks,
              isChecked = isChecked,
              onSetLink = { left, right ->
                if (right == null) matchLinks.remove(left)
                else {
                  matchLinks.entries.removeIf { it.value == right }
                  matchLinks[left] = right
                }
              },
              onSpeak = { speaker.speak(it) },
            )
          }
          PracticeSkill.READING -> {
            val (examTitle, content) = CurriculumRepository.allReadingSections[index]
            Text(text = "Bài đọc từ $examTitle", style = MaterialTheme.typography.titleMedium)
            ReadingSectionView(
              content = content,
              checkedItems = readChecked.value,
              onToggleChecked = { item ->
                val next = readChecked.value.toMutableSet()
                if (!next.add(item)) next.remove(item)
                readChecked.value = next
              },
              onSpeak = { speaker.speak(it) },
            )
          }
          PracticeSkill.WRITING -> {
            val (examTitle, content) = CurriculumRepository.allWritingSections[index]
            Text(text = "Mẫu viết từ $examTitle", style = MaterialTheme.typography.titleMedium)
            WritingSectionView(
              content = content,
              onSpeak = { speaker.speak(it) },
            )
          }
        }
        Spacer(modifier = Modifier.height(12.dp))
      }
    }
  }
}
