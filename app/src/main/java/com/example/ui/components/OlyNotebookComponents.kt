package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.MaliHandwritingFont
import com.example.ui.theme.MarigoldPrimary
import com.example.ui.theme.OlyGridBase
import com.example.ui.theme.OlyGridMajor
import com.example.ui.theme.OlyGridMinor
import com.example.ui.theme.OlyInkText
import com.example.ui.theme.WrongCoral

/**
 * Authentic Vietnamese 4-line primary-school "vở ô ly" display strip
 * for fill-in-the-blank word exercises.
 */
@Composable
fun OlyFillWordStrip(
  prefix: String,
  selectedAnswer: String?,
  suffix: String,
  isChecked: Boolean,
  isCorrect: Boolean,
  modifier: Modifier = Modifier,
) {
  val blankText = selectedAnswer?.ifBlank { " ... " } ?: " ... "
  val blankColor =
    when {
      isChecked && isCorrect -> CorrectGreen
      isChecked && !isCorrect -> WrongCoral
      selectedAnswer != null -> MarigoldPrimary
      else -> OlyGridBase
    }

  Box(
    modifier =
      modifier
        .fillMaxWidth()
        .height(74.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(Color(0xFFFCFEFF))
        .border(1.5.dp, OlyGridMajor, RoundedCornerShape(14.dp)),
    contentAlignment = Alignment.Center,
  ) {
    // 4-line Vietnamese vở ô ly grid
    Canvas(modifier = Modifier.fillMaxSize()) {
      val stepY = size.height / 5f
      for (i in 1..4) {
        val y = stepY * i
        drawLine(
          color = if (i == 4) OlyGridBase.copy(alpha = 0.55f) else OlyGridMinor,
          start = Offset(0f, y),
          end = Offset(size.width, y),
          strokeWidth = if (i == 4) 2.5f else 1.5f,
        )
      }
      val stepX = 28.dp.toPx()
      var x = stepX
      while (x < size.width) {
        drawLine(
          color = OlyGridMinor.copy(alpha = 0.7f),
          start = Offset(x, 0f),
          end = Offset(x, size.height),
          strokeWidth = 1f,
        )
        x += stepX
      }
    }

    Text(
      text =
        buildAnnotatedString {
          withStyle(SpanStyle(color = OlyInkText)) { append(prefix) }
          withStyle(SpanStyle(color = blankColor, fontWeight = FontWeight.Bold)) {
            append(if (selectedAnswer == null) " [ ? ] " else blankText)
          }
          withStyle(SpanStyle(color = OlyInkText)) { append(suffix) }
        },
      fontFamily = MaliHandwritingFont,
      fontSize = 26.sp,
      textAlign = TextAlign.Center,
      modifier = Modifier.padding(horizontal = 12.dp),
    )
  }
}

private data class DrawnStroke(
  val points: List<Offset>,
  val color: Color,
)

/**
 * Interactive Vietnamese "vở ô ly" handwriting practice canvas with faint trace guide.
 */
@Composable
fun OlyWritingCanvas(
  guideText: String,
  modifier: Modifier = Modifier,
) {
  val strokes = remember(guideText) { mutableStateListOf<DrawnStroke>() }
  var currentPoints by remember(guideText) { mutableStateOf<List<Offset>>(emptyList()) }
  var showGuide by remember { mutableStateOf(true) }
  var selectedPenColor by remember { mutableStateOf(Color(0xFF1E3A8A)) }

  val penColors =
    listOf(
      Color(0xFF1E3A8A), // Mực tím xanh
      Color(0xFFE46016), // Cam nắng
      Color(0xFF1F8A5B), // Xanh lá
      Color(0xFF7C3AED), // Tím học trò
    )

  Column(modifier = modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        penColors.forEach { color ->
          Surface(
            onClick = { selectedPenColor = color },
            shape = CircleShape,
            color = color,
            modifier =
              Modifier
                .size(28.dp)
                .border(
                  width = if (selectedPenColor == color) 3.dp else 1.dp,
                  color = if (selectedPenColor == color) MaterialTheme.colorScheme.onSurface else Color.White,
                  shape = CircleShape,
                ),
          ) {}
        }
      }

      Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(
          onClick = { showGuide = !showGuide },
          modifier = Modifier.testTag("toggle_trace_guide_button"),
        ) {
          Icon(
            imageVector = if (showGuide) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
            contentDescription = if (showGuide) "Ẩn chữ mẫu" else "Hiện chữ mẫu",
          )
        }
        IconButton(
          onClick = {
            if (strokes.isNotEmpty()) {
              strokes.removeAt(strokes.lastIndex)
            }
          },
          enabled = strokes.isNotEmpty(),
          modifier = Modifier.testTag("undo_stroke_button"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.Undo,
            contentDescription = "Hoàn tác nét viết",
          )
        }
        IconButton(
          onClick = {
            strokes.clear()
            currentPoints = emptyList()
          },
          enabled = strokes.isNotEmpty(),
          modifier = Modifier.testTag("clear_writing_button"),
        ) {
          Icon(
            imageVector = Icons.Rounded.DeleteOutline,
            contentDescription = "Xóa bảng viết",
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(6.dp))

    Box(
      modifier =
        Modifier
          .fillMaxWidth()
          .height(210.dp)
          .clip(RoundedCornerShape(18.dp))
          .background(Color(0xFFFCFEFF))
          .border(2.dp, OlyGridMajor, RoundedCornerShape(18.dp)),
      contentAlignment = Alignment.Center,
    ) {
      // Ruling grid + trace guide
      Canvas(modifier = Modifier.fillMaxSize()) {
        val rowHeight = size.height / 2f
        for (band in 0..1) {
          val topY = band * rowHeight
          val stepY = rowHeight / 5f
          for (i in 1..4) {
            val y = topY + stepY * i
            drawLine(
              color = if (i == 4) OlyGridBase.copy(alpha = 0.6f) else OlyGridMinor,
              start = Offset(0f, y),
              end = Offset(size.width, y),
              strokeWidth = if (i == 4) 2.5f else 1.5f,
              pathEffect = if (i == 2 || i == 3) PathEffect.dashPathEffect(floatArrayOf(6f, 6f)) else null,
            )
          }
        }
        val stepX = 32.dp.toPx()
        var x = stepX
        while (x < size.width) {
          drawLine(
            color = OlyGridMinor.copy(alpha = 0.7f),
            start = Offset(x, 0f),
            end = Offset(x, size.height),
            strokeWidth = 1f,
          )
          x += stepX
        }
      }

      if (showGuide) {
        Text(
          text = guideText,
          fontFamily = MaliHandwritingFont,
          fontSize = if (guideText.length > 18) 28.sp else 40.sp,
          lineHeight = 46.sp,
          color = OlyGridBase.copy(alpha = 0.22f),
          textAlign = TextAlign.Center,
          modifier = Modifier.padding(horizontal = 16.dp),
        )
      }

      // Interactive handwriting surface
      Canvas(
        modifier =
          Modifier
            .fillMaxSize()
            .testTag("oly_writing_canvas")
            .pointerInput(guideText, selectedPenColor) {
              detectDragGestures(
                onDragStart = { offset -> currentPoints = listOf(offset) },
                onDrag = { change, _ ->
                  change.consume()
                  currentPoints = currentPoints + change.position
                },
                onDragEnd = {
                  if (currentPoints.isNotEmpty()) {
                    strokes.add(DrawnStroke(currentPoints, selectedPenColor))
                    currentPoints = emptyList()
                  }
                },
                onDragCancel = { currentPoints = emptyList() },
              )
            },
      ) {
        fun drawPoints(pts: List<Offset>, color: Color) {
          if (pts.size == 1) {
            drawCircle(color = color, radius = 4.dp.toPx(), center = pts.first())
            return
          }
          if (pts.size < 2) return
          val path =
            Path().apply {
              moveTo(pts.first().x, pts.first().y)
              for (i in 1 until pts.size) {
                lineTo(pts[i].x, pts[i].y)
              }
            }
          drawPath(
            path = path,
            color = color,
            style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round),
          )
        }

        strokes.forEach { drawPoints(it.points, it.color) }
        if (currentPoints.isNotEmpty()) {
          drawPoints(currentPoints, selectedPenColor)
        }
      }

      if (strokes.isEmpty()) {
        Text(
          text = "Bé dùng ngón tay viết lên dòng kẻ ô ly nhé",
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
          modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 8.dp),
        )
      }
    }
  }
}
