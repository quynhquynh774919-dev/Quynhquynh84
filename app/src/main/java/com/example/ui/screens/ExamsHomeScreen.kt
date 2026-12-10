package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.ExamPaper
import com.example.model.ExamProgress
import com.example.model.PracticeSkill
import com.example.ui.theme.CorrectSurface
import com.example.ui.theme.GoldStar
import com.example.ui.theme.LeafSecondary
import com.example.ui.theme.MarigoldPrimary
import com.example.viewmodel.ExamFilter
import com.example.viewmodel.HomeUiState
import java.util.Locale

@Composable
fun ExamsHomeScreen(
  uiState: HomeUiState,
  onSelectFilter: (ExamFilter) -> Unit,
  onOpenExam: (Int) -> Unit,
  onOpenActivationModal: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BoxWithConstraints(modifier = modifier.fillMaxSize()) {
    val columns = if (maxWidth >= 680.dp) 2 else 1

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
      LazyVerticalGrid(
        columns = GridCells.Fixed(columns),
        modifier = Modifier.widthIn(max = 960.dp).fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        // Top Utility Bar with "Nhập mã kích hoạt" button at top-right
        item(span = { GridItemSpan(columns) }) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Text(
              text = "Tiếng Việt 1",
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.primary,
            )
            OutlinedButton(
              onClick = onOpenActivationModal,
              shape = RoundedCornerShape(14.dp),
              contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
              colors =
                if (uiState.prefs.isUnlocked) {
                  ButtonDefaults.outlinedButtonColors(
                    containerColor = CorrectSurface,
                    contentColor = LeafSecondary,
                  )
                } else {
                  ButtonDefaults.outlinedButtonColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary,
                  )
                },
              modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("open_activation_modal_button"),
            ) {
              Icon(
                imageVector = if (uiState.prefs.isUnlocked) Icons.Rounded.Verified else Icons.Rounded.Key,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = if (uiState.prefs.isUnlocked) "Đã mở khóa" else "Nhập mã kích hoạt",
                style = MaterialTheme.typography.labelLarge,
              )
            }
          }
        }

        item(span = { GridItemSpan(columns) }) {
          HeroSummaryBanner(uiState = uiState)
        }

        item(span = { GridItemSpan(columns) }) {
          Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            ExamFilter.entries.forEach { filter ->
              val selected = uiState.filter == filter
              FilterChip(
                selected = selected,
                onClick = { onSelectFilter(filter) },
                label = { Text(filter.label) },
                colors =
                  FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                  ),
                modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("filter_${filter.name}"),
              )
            }
          }
        }

        if (uiState.filteredExams.isEmpty()) {
          item(span = { GridItemSpan(columns) }) {
            Card(
              shape = RoundedCornerShape(22.dp),
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.fillMaxWidth().padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.AutoStories,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(44.dp),
                )
                Text(
                  text = "Chưa có đề nào trong mục này",
                  style = MaterialTheme.typography.titleMedium,
                )
                Text(
                  text = "Bé hãy chọn bộ lọc \"Tất cả (25)\" để làm các đề thi Tiếng Việt lớp 1 nhé!",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        } else {
          items(uiState.filteredExams, key = { it.id }) { exam ->
            val unlocked = uiState.prefs.isExamUnlocked(exam.id)
            ExamCard(
              exam = exam,
              isUnlocked = unlocked,
              isPackageActivated = uiState.prefs.isUnlocked,
              progress = uiState.prefs.progressByExam[exam.id],
              onClick = {
                if (unlocked) onOpenExam(exam.id) else onOpenActivationModal()
              },
            )
          }
        }
      }
    }
  }
}

@Composable
private fun HeroSummaryBanner(uiState: HomeUiState) {
  val prefs = uiState.prefs
  val avgFormatted =
    if (prefs.completedCount == 0) "—" else String.format(Locale.US, "%.1f", prefs.averageScore)

  Card(
    shape = RoundedCornerShape(26.dp),
    colors = CardDefaults.cardColors(containerColor = Color.Transparent),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Box(
      modifier =
        Modifier
          .fillMaxWidth()
          .drawBehind {
            drawRect(
              brush =
                Brush.linearGradient(
                  colors = listOf(Color(0xFFF97316), Color(0xFFEA580C), Color(0xFFD97706)),
                )
            )
            drawCircle(
              color = Color.White.copy(alpha = 0.12f),
              radius = size.height * 0.65f,
              center = Offset(size.width * 0.92f, size.height * 0.18f),
            )
            drawCircle(
              color = Color.White.copy(alpha = 0.08f),
              radius = size.height * 0.45f,
              center = Offset(size.width * 0.12f, size.height * 0.95f),
            )
          }
          .padding(20.dp),
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Surface(
              color = Color.White.copy(alpha = 0.22f),
              shape = CircleShape,
            ) {
              Text(
                text = if (prefs.isUnlocked) "Trọn bộ 25 đề • Đã kích hoạt" else "Học kì 1 • Miễn phí Đề 1–3",
                style = MaterialTheme.typography.labelMedium,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
              )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
              text = "Bộ 25 Đề Tiếng Việt",
              style = MaterialTheme.typography.headlineMedium,
              color = Color.White,
            )
            Text(
              text = "Điền vần ô ly, nối chữ, luyện đọc & tập viết",
              style = MaterialTheme.typography.bodyMedium,
              color = Color.White.copy(alpha = 0.92f),
            )
          }
          Surface(
            shape = CircleShape,
            color = Color.White.copy(alpha = 0.2f),
            modifier = Modifier.size(56.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Rounded.School,
                contentDescription = "Ôn tập Tiếng Việt lớp 1",
                tint = Color.White,
                modifier = Modifier.size(30.dp),
              )
            }
          }
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          StatPill(
            label = "Đã làm",
            value = "${prefs.completedCount}/25 đề",
            modifier = Modifier.weight(1f),
          )
          StatPill(
            label = "Điểm TB",
            value = avgFormatted,
            modifier = Modifier.weight(1f),
          )
          StatPill(
            label = "Sao thưởng",
            value = "${prefs.totalStars} ★",
            modifier = Modifier.weight(1f),
          )
        }
      }
    }
  }
}

@Composable
private fun StatPill(
  label: String,
  value: String,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = Color.White.copy(alpha = 0.2f),
    shape = RoundedCornerShape(16.dp),
    modifier = modifier,
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Text(
        text = value,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = Color.White,
      )
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        color = Color.White.copy(alpha = 0.9f),
      )
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ExamCard(
  exam: ExamPaper,
  isUnlocked: Boolean,
  isPackageActivated: Boolean,
  progress: ExamProgress?,
  onClick: () -> Unit,
) {
  val attempted = (progress?.attempts ?: 0) > 0
  val bestScore = progress?.bestScore ?: 0f

  Card(
    onClick = onClick,
    shape = RoundedCornerShape(22.dp),
    colors =
      CardDefaults.cardColors(
        containerColor =
          if (isUnlocked) MaterialTheme.colorScheme.surface
          else MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
      ),
    border =
      BorderStroke(
        width = if (attempted) 1.5.dp else 1.dp,
        color =
          when {
            !isUnlocked -> MaterialTheme.colorScheme.outline
            attempted -> LeafSecondary.copy(alpha = 0.5f)
            else -> MaterialTheme.colorScheme.outlineVariant
          },
      ),
    elevation = CardDefaults.cardElevation(defaultElevation = if (isUnlocked) 1.dp else 0.dp),
    modifier = Modifier.fillMaxWidth().testTag("exam_card_${exam.id}"),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          modifier = Modifier.weight(1f),
        ) {
          Surface(
            shape = RoundedCornerShape(14.dp),
            color =
              when {
                !isUnlocked -> MaterialTheme.colorScheme.surfaceVariant
                attempted -> MaterialTheme.colorScheme.secondaryContainer
                else -> MaterialTheme.colorScheme.primaryContainer
              },
            modifier = Modifier.size(46.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              if (!isUnlocked) {
                Icon(
                  imageVector = Icons.Rounded.Lock,
                  contentDescription = "Đề bị khóa",
                  tint = MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.size(22.dp),
                )
              } else {
                Text(
                  text = "${exam.id}",
                  style = MaterialTheme.typography.titleLarge,
                  color =
                    if (attempted) MaterialTheme.colorScheme.onSecondaryContainer
                    else MaterialTheme.colorScheme.onPrimaryContainer,
                )
              }
            }
          }
          Column(modifier = Modifier.weight(1f)) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Text(
                text = exam.title,
                style = MaterialTheme.typography.titleLarge,
              )
              if (!isUnlocked) {
                Text(
                  text = "🔒",
                  style = MaterialTheme.typography.titleSmall,
                )
              } else if (exam.id in 1..3 && !isPackageActivated) {
                Surface(
                  color = MaterialTheme.colorScheme.secondaryContainer,
                  shape = RoundedCornerShape(8.dp),
                ) {
                  Text(
                    text = "Miễn phí",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                  )
                }
              } else if (attempted) {
                Icon(
                  imageVector = Icons.Rounded.CheckCircle,
                  contentDescription = "Đã hoàn thành",
                  tint = LeafSecondary,
                  modifier = Modifier.size(18.dp),
                )
              }
            }
            Text(
              text = exam.subtitle,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }

        if (attempted && isUnlocked) {
          Surface(
            color = Color(0xFFFEF3C7),
            shape = RoundedCornerShape(12.dp),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(3.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = null,
                tint = GoldStar,
                modifier = Modifier.size(16.dp),
              )
              Text(
                text = String.format(Locale.US, "%.1f", bestScore),
                style = MaterialTheme.typography.labelLarge,
                color = Color(0xFF92400E),
              )
            }
          }
        }
      }

      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        exam.skills.forEach { skill ->
          val (label, bg, fg) =
            when (skill) {
              PracticeSkill.FILL_BLANK ->
                Triple("Điền vần", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
              PracticeSkill.MATCH_TEXT ->
                Triple("Nối chữ", MaterialTheme.colorScheme.tertiaryContainer, MaterialTheme.colorScheme.onTertiaryContainer)
              PracticeSkill.MATCH_PICTURE ->
                Triple("Nối hình", Color(0xFFFCE7F3), Color(0xFF9D174D))
              PracticeSkill.READING ->
                Triple("Luyện đọc", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer)
              PracticeSkill.WRITING ->
                Triple("Tập viết", Color(0xFFEDE9FE), Color(0xFF5B21B6))
            }
          Surface(color = bg, shape = RoundedCornerShape(8.dp)) {
            Text(
              text = label,
              style = MaterialTheme.typography.labelSmall,
              color = fg,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = "Vần: ${exam.focusRhymes.joinToString(", ")}",
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.weight(1f),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Button(
          onClick = onClick,
          shape = RoundedCornerShape(14.dp),
          colors =
            ButtonDefaults.buttonColors(
              containerColor =
                when {
                  !isUnlocked -> MaterialTheme.colorScheme.surfaceVariant
                  attempted -> LeafSecondary
                  else -> MarigoldPrimary
                },
              contentColor =
                if (!isUnlocked) MaterialTheme.colorScheme.onSurfaceVariant else Color.White,
            ),
          contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
          modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("start_exam_${exam.id}"),
        ) {
          Icon(
            imageVector =
              when {
                !isUnlocked -> Icons.Rounded.Lock
                attempted -> Icons.AutoMirrored.Rounded.ArrowForward
                else -> Icons.Rounded.PlayArrow
              },
            contentDescription = null,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            when {
              !isUnlocked -> "Mở khóa"
              attempted -> "Làm lại"
              else -> "Làm bài"
            }
          )
        }
      }
    }
  }
}
