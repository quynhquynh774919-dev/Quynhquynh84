package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ExamSection
import com.example.model.FillBlankItem
import com.example.model.MatchPicturePair
import com.example.model.MatchTextPair
import com.example.model.ReadingContent
import com.example.model.WritingContent
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectSurface
import com.example.ui.theme.MaliHandwritingFont
import com.example.ui.theme.MatchPairColors
import com.example.ui.theme.WrongCoral
import com.example.ui.theme.WrongSurface
import kotlin.random.Random

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FillBlankSectionView(
  section: ExamSection.FillBlank,
  answers: Map<String, String>,
  isChecked: Boolean,
  onSelectAnswer: (itemId: String, value: String) -> Unit,
  onSpeak: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(14.dp)) {
    section.items.forEachIndexed { index, item ->
      FillBlankItemCard(
        index = index + 1,
        item = item,
        selected = answers[item.id],
        isChecked = isChecked,
        onSelect = { onSelectAnswer(item.id, it) },
        onSpeak = { onSpeak(item.fullWord) },
      )
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FillBlankItemCard(
  index: Int,
  item: FillBlankItem,
  selected: String?,
  isChecked: Boolean,
  onSelect: (String) -> Unit,
  onSpeak: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val isCorrect = selected == item.correctAnswer
  val containerColor =
    when {
      isChecked && isCorrect -> CorrectSurface.copy(alpha = 0.55f)
      isChecked && !isCorrect -> WrongSurface.copy(alpha = 0.55f)
      else -> MaterialTheme.colorScheme.surface
    }

  Card(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = containerColor),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Surface(
          color = MaterialTheme.colorScheme.primaryContainer,
          shape = CircleShape,
        ) {
          Text(
            text = "Câu $index",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
          )
        }
        Surface(
          onClick = onSpeak,
          shape = RoundedCornerShape(12.dp),
          color = MaterialTheme.colorScheme.tertiaryContainer,
          modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("speak_word_${item.id}"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
              contentDescription = "Nghe từ mẫu",
              tint = MaterialTheme.colorScheme.onTertiaryContainer,
              modifier = Modifier.size(20.dp),
            )
            Text(
              text = "Nghe",
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.onTertiaryContainer,
            )
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        if (item.illustration != null) {
          CurriculumIllustration(
            key = item.illustration,
            modifier = Modifier.size(82.dp),
          )
        }
        OlyFillWordStrip(
          prefix = item.prefix,
          selectedAnswer = selected,
          suffix = item.suffix,
          isChecked = isChecked,
          isCorrect = isCorrect,
          modifier = Modifier.weight(1f),
        )
      }

      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        item.choices.forEach { choice ->
          val isChosen = selected == choice
          FilterChip(
            selected = isChosen,
            onClick = { if (!isChecked) onSelect(choice) },
            label = {
              Text(
                text = choice,
                fontFamily = MaliHandwritingFont,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
              )
            },
            shape = RoundedCornerShape(14.dp),
            colors =
              FilterChipDefaults.filterChipColors(
                selectedContainerColor = MaterialTheme.colorScheme.primary,
                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
              ),
            modifier =
              Modifier
                .defaultMinSize(minHeight = 48.dp)
                .testTag("choice_${item.id}_$choice"),
          )
        }
      }

      if (isChecked) {
        Text(
          text =
            if (isCorrect) {
              "Chính xác: ${item.fullWord}"
            } else {
              "Đáp án đúng: ${item.fullWord} (điền \"${item.correctAnswer}\")"
            },
          style = MaterialTheme.typography.bodyMedium,
          fontWeight = FontWeight.SemiBold,
          color = if (isCorrect) CorrectGreen else WrongCoral,
        )
      }
    }
  }
}

@Composable
fun MatchTextSectionView(
  section: ExamSection.MatchText,
  userLinks: Map<String, String>,
  isChecked: Boolean,
  onSetLink: (leftId: String, rightId: String?) -> Unit,
  onSpeak: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val shuffledRight =
    remember(section.id) {
      val list = section.pairs.toMutableList()
      list.shuffle(Random(section.id.hashCode()))
      list
    }
  var activeLeftId by remember(section.id) { mutableStateOf<String?>(null) }

  Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
    Text(
      text =
        if (activeLeftId == null) {
          "Chạm 1 ô bên trái rồi chạm ô tương ứng bên phải để nối."
        } else {
          "Đang chọn vế trái — hãy chạm vào ô bên phải để nối!"
        },
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.primary,
      fontWeight = FontWeight.SemiBold,
    )

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      // Left Column
      Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        section.pairs.forEachIndexed { idx, pair ->
          val linkedRightId = userLinks[pair.id]
          val pairColor = MatchPairColors[idx % MatchPairColors.size]
          val isSelected = activeLeftId == pair.id
          val isCorrect = linkedRightId == pair.id

          val bgColor =
            when {
              isChecked && isCorrect -> CorrectSurface
              isChecked && !isCorrect -> WrongSurface
              isSelected -> MaterialTheme.colorScheme.primaryContainer
              linkedRightId != null -> pairColor.copy(alpha = 0.14f)
              else -> MaterialTheme.colorScheme.surface
            }
          val borderColor =
            when {
              isChecked && isCorrect -> CorrectGreen
              isChecked && !isCorrect -> WrongCoral
              isSelected -> MaterialTheme.colorScheme.primary
              linkedRightId != null -> pairColor
              else -> MaterialTheme.colorScheme.outlineVariant
            }

          Surface(
            onClick = {
              if (!isChecked) {
                if (linkedRightId != null && activeLeftId == null) {
                  onSetLink(pair.id, null)
                } else {
                  activeLeftId = if (isSelected) null else pair.id
                }
              } else {
                onSpeak("${pair.leftText} ${pair.rightText}")
              }
            },
            shape = RoundedCornerShape(16.dp),
            color = bgColor,
            border = BorderStroke(if (isSelected || linkedRightId != null) 2.dp else 1.dp, borderColor),
            modifier =
              Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 60.dp)
                .testTag("match_left_${pair.id}"),
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Surface(
                shape = CircleShape,
                color = if (linkedRightId != null || isSelected) pairColor else MaterialTheme.colorScheme.surfaceVariant,
              ) {
                Text(
                  text = "${idx + 1}",
                  style = MaterialTheme.typography.labelMedium,
                  color = if (linkedRightId != null || isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                )
              }
              Text(
                text = pair.leftText,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f),
              )
            }
          }
        }
      }

      // Right Column
      Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        shuffledRight.forEach { rightPair ->
          val linkedLeftEntry = userLinks.entries.firstOrNull { it.value == rightPair.id }
          val linkedLeftIndex =
            linkedLeftEntry?.let { entry -> section.pairs.indexOfFirst { it.id == entry.key } }
          val pairColor =
            linkedLeftIndex?.takeIf { it >= 0 }?.let { MatchPairColors[it % MatchPairColors.size] }
          val isCorrect = linkedLeftEntry?.key == rightPair.id

          val bgColor =
            when {
              isChecked && isCorrect -> CorrectSurface
              isChecked && !isCorrect -> WrongSurface
              pairColor != null -> pairColor.copy(alpha = 0.14f)
              else -> MaterialTheme.colorScheme.surface
            }
          val borderColor =
            when {
              isChecked && isCorrect -> CorrectGreen
              isChecked && !isCorrect -> WrongCoral
              pairColor != null -> pairColor
              else -> MaterialTheme.colorScheme.outlineVariant
            }

          Surface(
            onClick = {
              if (!isChecked) {
                val left = activeLeftId
                if (left != null) {
                  onSetLink(left, rightPair.id)
                  activeLeftId = null
                } else if (linkedLeftEntry != null) {
                  onSetLink(linkedLeftEntry.key, null)
                }
              }
            },
            shape = RoundedCornerShape(16.dp),
            color = bgColor,
            border = BorderStroke(if (pairColor != null) 2.dp else 1.dp, borderColor),
            modifier =
              Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 60.dp)
                .testTag("match_right_${rightPair.id}"),
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              if (linkedLeftIndex != null && linkedLeftIndex >= 0 && pairColor != null) {
                Surface(shape = CircleShape, color = pairColor) {
                  Text(
                    text = "${linkedLeftIndex + 1}",
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                  )
                }
              }
              Text(
                text = rightPair.rightText,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f),
              )
            }
          }
        }
      }
    }

    if (isChecked) {
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
      ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text = "Đáp án đúng:",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
          )
          section.pairs.forEach { pair ->
            Text(
              text = "• ${pair.leftText} — ${pair.rightText}",
              style = MaterialTheme.typography.bodySmall,
            )
          }
        }
      }
    }
  }
}

@Composable
fun MatchPictureSectionView(
  section: ExamSection.MatchPicture,
  userLinks: Map<String, String>,
  isChecked: Boolean,
  onSetLink: (leftId: String, rightId: String?) -> Unit,
  onSpeak: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val shuffledImages =
    remember(section.id) {
      val list = section.pairs.toMutableList()
      list.shuffle(Random(section.id.hashCode() + 17))
      list
    }
  var activeLeftId by remember(section.id) { mutableStateOf<String?>(null) }

  Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
    Text(
      text =
        if (activeLeftId == null) {
          "Chạm 1 từ bên trái rồi chạm hình vẽ tương ứng bên phải."
        } else {
          "Hãy chạm vào hình vẽ phù hợp ở bên phải!"
        },
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.primary,
      fontWeight = FontWeight.SemiBold,
    )

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      // Words Column
      Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        section.pairs.forEachIndexed { idx, pair ->
          val linkedRightId = userLinks[pair.id]
          val pairColor = MatchPairColors[idx % MatchPairColors.size]
          val isSelected = activeLeftId == pair.id
          val isCorrect = linkedRightId == pair.id

          Surface(
            onClick = {
              onSpeak(pair.label)
              if (!isChecked) {
                if (linkedRightId != null && activeLeftId == null) {
                  onSetLink(pair.id, null)
                } else {
                  activeLeftId = if (isSelected) null else pair.id
                }
              }
            },
            shape = RoundedCornerShape(16.dp),
            color =
              when {
                isChecked && isCorrect -> CorrectSurface
                isChecked && !isCorrect -> WrongSurface
                isSelected -> MaterialTheme.colorScheme.primaryContainer
                linkedRightId != null -> pairColor.copy(alpha = 0.14f)
                else -> MaterialTheme.colorScheme.surface
              },
            border =
              BorderStroke(
                width = if (isSelected || linkedRightId != null) 2.dp else 1.dp,
                color =
                  when {
                    isChecked && isCorrect -> CorrectGreen
                    isChecked && !isCorrect -> WrongCoral
                    isSelected -> MaterialTheme.colorScheme.primary
                    linkedRightId != null -> pairColor
                    else -> MaterialTheme.colorScheme.outlineVariant
                  },
              ),
            modifier =
              Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 82.dp)
                .testTag("pic_word_${pair.id}"),
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Surface(
                shape = CircleShape,
                color = if (linkedRightId != null || isSelected) pairColor else MaterialTheme.colorScheme.surfaceVariant,
              ) {
                Text(
                  text = "${idx + 1}",
                  style = MaterialTheme.typography.labelMedium,
                  color = if (linkedRightId != null || isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                )
              }
              Text(
                text = pair.label,
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.weight(1f),
              )
            }
          }
        }
      }

      // Illustrations Column
      Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        shuffledImages.forEach { rightPair ->
          val linkedLeftEntry = userLinks.entries.firstOrNull { it.value == rightPair.id }
          val linkedLeftIndex =
            linkedLeftEntry?.let { entry -> section.pairs.indexOfFirst { it.id == entry.key } }
          val pairColor =
            linkedLeftIndex?.takeIf { it >= 0 }?.let { MatchPairColors[it % MatchPairColors.size] }
          val isCorrect = linkedLeftEntry?.key == rightPair.id

          Surface(
            onClick = {
              if (!isChecked) {
                val left = activeLeftId
                if (left != null) {
                  onSetLink(left, rightPair.id)
                  activeLeftId = null
                } else if (linkedLeftEntry != null) {
                  onSetLink(linkedLeftEntry.key, null)
                }
              }
            },
            shape = RoundedCornerShape(16.dp),
            color =
              when {
                isChecked && isCorrect -> CorrectSurface
                isChecked && !isCorrect -> WrongSurface
                pairColor != null -> pairColor.copy(alpha = 0.14f)
                else -> MaterialTheme.colorScheme.surface
              },
            border =
              BorderStroke(
                width = if (pairColor != null) 2.dp else 1.dp,
                color =
                  when {
                    isChecked && isCorrect -> CorrectGreen
                    isChecked && !isCorrect -> WrongCoral
                    pairColor != null -> pairColor
                    else -> MaterialTheme.colorScheme.outlineVariant
                  },
              ),
            modifier =
              Modifier
                .fillMaxWidth()
                .height(82.dp)
                .testTag("pic_img_${rightPair.id}"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              CurriculumIllustration(
                key = rightPair.illustration,
                modifier = Modifier.size(66.dp),
              )
              if (linkedLeftIndex != null && linkedLeftIndex >= 0 && pairColor != null) {
                Surface(shape = CircleShape, color = pairColor) {
                  Text(
                    text = "${linkedLeftIndex + 1}",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                  )
                }
              } else if (isChecked) {
                Text(
                  text = rightPair.label,
                  style = MaterialTheme.typography.labelSmall,
                  textAlign = TextAlign.End,
                  modifier = Modifier.padding(start = 6.dp),
                )
              }
            }
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ReadingSectionView(
  content: ReadingContent,
  checkedItems: Set<String>,
  onToggleChecked: (String) -> Unit,
  onSpeak: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
    // 1. Vần
    ReadingGroupCard(
      title = "a) Đọc thành tiếng các vần",
      items = content.rhymes,
      checkedItems = checkedItems,
      onToggle = onToggleChecked,
      onSpeak = onSpeak,
      isGridChips = true,
    )
    // 2. Từ ngữ
    ReadingGroupCard(
      title = "b) Đọc thành tiếng các từ ngữ",
      items = content.words,
      checkedItems = checkedItems,
      onToggle = onToggleChecked,
      onSpeak = onSpeak,
      isGridChips = true,
    )
    // 3. Câu văn
    ReadingGroupCard(
      title = "c) Đọc thành tiếng các câu văn",
      items = content.sentences,
      checkedItems = checkedItems,
      onToggle = onToggleChecked,
      onSpeak = onSpeak,
      isGridChips = false,
    )
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ReadingGroupCard(
  title: String,
  items: List<String>,
  checkedItems: Set<String>,
  onToggle: (String) -> Unit,
  onSpeak: (String) -> Unit,
  isGridChips: Boolean,
) {
  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary,
      )
      if (isGridChips) {
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          items.forEach { text ->
            val checked = checkedItems.contains(text)
            Surface(
              onClick = { onSpeak(text) },
              shape = RoundedCornerShape(14.dp),
              color = if (checked) CorrectSurface else MaterialTheme.colorScheme.surfaceVariant,
              border = BorderStroke(1.dp, if (checked) CorrectGreen else MaterialTheme.colorScheme.outline),
              modifier = Modifier.defaultMinSize(minHeight = 48.dp),
            ) {
              Row(
                modifier = Modifier.padding(start = 12.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Icon(
                  imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                  contentDescription = "Nghe đọc $text",
                  modifier = Modifier.size(18.dp),
                  tint = MaterialTheme.colorScheme.tertiary,
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = text,
                  fontFamily = MaliHandwritingFont,
                  fontSize = 18.sp,
                  fontWeight = FontWeight.Bold,
                )
                IconButton(onClick = { onToggle(text) }) {
                  Icon(
                    imageVector =
                      if (checked) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                    contentDescription = if (checked) "Đã đọc $text" else "Đánh dấu đã đọc $text",
                    tint = if (checked) CorrectGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
            }
          }
        }
      } else {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          items.forEach { sentence ->
            val checked = checkedItems.contains(sentence)
            Surface(
              onClick = { onSpeak(sentence) },
              shape = RoundedCornerShape(14.dp),
              color = if (checked) CorrectSurface else MaterialTheme.colorScheme.surfaceVariant,
              border = BorderStroke(1.dp, if (checked) CorrectGreen else MaterialTheme.colorScheme.outline),
              modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 56.dp),
            ) {
              Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                  contentDescription = "Nghe câu văn",
                  tint = MaterialTheme.colorScheme.tertiary,
                )
                Text(
                  text = sentence,
                  style = MaterialTheme.typography.bodyLarge,
                  modifier = Modifier.weight(1f),
                )
                IconButton(onClick = { onToggle(sentence) }) {
                  Icon(
                    imageVector =
                      if (checked) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                    contentDescription = if (checked) "Đã đọc" else "Đánh dấu đã đọc",
                    tint = if (checked) CorrectGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
            }
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WritingSectionView(
  content: WritingContent,
  onSpeak: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val allPrompts = remember(content) { content.rhymes + content.words + content.lines }
  var selectedPrompt by remember(content) { mutableStateOf(allPrompts.firstOrNull() ?: "a") }

  Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(14.dp)) {
    Card(
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
      Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
          text = "Chọn mẫu chữ để tập viết trên vở ô ly:",
          style = MaterialTheme.typography.titleSmall,
          color = MaterialTheme.colorScheme.primary,
        )

        if (content.rhymes.isNotEmpty()) {
          Text(text = "Vần:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
          FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            content.rhymes.forEach { rhyme ->
              PromptChip(
                text = rhyme,
                selected = selectedPrompt == rhyme,
                onClick = {
                  selectedPrompt = rhyme
                  onSpeak(rhyme)
                },
              )
            }
          }
        }

        if (content.words.isNotEmpty()) {
          Text(text = "Từ ngữ:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
          FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            content.words.forEach { word ->
              PromptChip(
                text = word,
                selected = selectedPrompt == word,
                onClick = {
                  selectedPrompt = word
                  onSpeak(word)
                },
              )
            }
          }
        }

        if (content.lines.isNotEmpty()) {
          Text(text = "Câu / Dòng thơ:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
          Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            content.lines.forEach { line ->
              PromptChip(
                text = line,
                selected = selectedPrompt == line,
                onClick = {
                  selectedPrompt = line
                  onSpeak(line)
                },
              )
            }
          }
        }
      }
    }

    OlyWritingCanvas(guideText = selectedPrompt)
  }
}

@Composable
private fun PromptChip(
  text: String,
  selected: Boolean,
  onClick: () -> Unit,
) {
  FilterChip(
    selected = selected,
    onClick = onClick,
    label = {
      Text(
        text = text,
        fontFamily = MaliHandwritingFont,
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold,
      )
    },
    shape = RoundedCornerShape(12.dp),
    colors =
      FilterChipDefaults.filterChipColors(
        selectedContainerColor = MaterialTheme.colorScheme.primary,
        selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
      ),
    modifier = Modifier.defaultMinSize(minHeight = 48.dp),
  )
}
