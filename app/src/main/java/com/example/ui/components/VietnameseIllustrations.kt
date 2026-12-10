package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.model.IllustrationKey
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun CurriculumIllustration(
  key: IllustrationKey,
  modifier: Modifier = Modifier,
  backgroundColor: Color = Color(0xFFFFF8EC),
) {
  Box(
    modifier =
      modifier
        .clip(RoundedCornerShape(16.dp))
        .background(backgroundColor)
        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
        .padding(8.dp)
  ) {
    Canvas(modifier = Modifier.fillMaxSize()) {
      drawIllustration(key)
    }
  }
}

private fun DrawScope.drawIllustration(key: IllustrationKey) {
  val w = size.width
  val h = size.height
  val cx = w / 2f
  val cy = h / 2f
  val r = minOf(w, h) * 0.38f

  when (key) {
    IllustrationKey.CON_TRAN -> {
      val path =
        Path().apply {
          moveTo(w * 0.16f, h * 0.65f)
          cubicTo(w * 0.28f, h * 0.25f, w * 0.45f, h * 0.8f, w * 0.58f, h * 0.45f)
          cubicTo(w * 0.7f, h * 0.18f, w * 0.85f, h * 0.42f, w * 0.78f, h * 0.68f)
        }
      drawPath(path, color = Color(0xFF4D7C0F), style = Stroke(w * 0.12f, cap = StrokeCap.Round))
      drawPath(
        path,
        color = Color(0xFFD9F99D),
        style =
          Stroke(
            w * 0.05f,
            cap = StrokeCap.Round,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 12f)),
          ),
      )
      drawCircle(Color(0xFF365314), radius = r * 0.22f, center = Offset(w * 0.78f, h * 0.68f))
      drawCircle(Color.White, radius = r * 0.06f, center = Offset(w * 0.81f, h * 0.66f))
    }

    IllustrationKey.QUA_CHUONG -> {
      val bell =
        Path().apply {
          moveTo(cx, h * 0.18f)
          cubicTo(cx - r * 0.75f, h * 0.2f, cx - r * 0.65f, h * 0.58f, cx - r * 0.9f, h * 0.72f)
          lineTo(cx + r * 0.9f, h * 0.72f)
          cubicTo(cx + r * 0.65f, h * 0.58f, cx + r * 0.75f, h * 0.2f, cx, h * 0.18f)
          close()
        }
      drawCircle(Color(0xFFB45309), radius = r * 0.16f, center = Offset(cx, h * 0.76f))
      drawPath(bell, color = Color(0xFFF59E0B))
      drawPath(bell, color = Color(0xFFB45309), style = Stroke(3.5f))
      drawCircle(Color(0xFFFDE68A), radius = r * 0.14f, center = Offset(cx, h * 0.15f))
    }

    IllustrationKey.CON_TEM -> {
      drawRoundRect(
        color = Color(0xFFFEF3C7),
        topLeft = Offset(w * 0.18f, h * 0.2f),
        size = Size(w * 0.64f, h * 0.6f),
        cornerRadius = CornerRadius(6f, 6f),
      )
      drawRoundRect(
        color = Color(0xFFD97706),
        topLeft = Offset(w * 0.18f, h * 0.2f),
        size = Size(w * 0.64f, h * 0.6f),
        style =
          Stroke(
            width = 5f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)),
          ),
      )
      drawRect(Color(0xFF93C5FD), Offset(w * 0.26f, h * 0.28f), Size(w * 0.48f, h * 0.36f))
      drawCircle(Color(0xFFEF4444), radius = r * 0.2f, center = Offset(w * 0.6f, h * 0.44f))
      drawLine(Color(0xFF1E3A8A), Offset(w * 0.26f, h * 0.72f), Offset(w * 0.68f, h * 0.72f), 4f)
    }

    IllustrationKey.CHUM_NHAN -> {
      drawLine(Color(0xFF78350F), Offset(cx, h * 0.16f), Offset(cx - r * 0.35f, h * 0.42f), 5f)
      drawLine(Color(0xFF78350F), Offset(cx, h * 0.16f), Offset(cx + r * 0.35f, h * 0.42f), 5f)
      drawLine(Color(0xFF78350F), Offset(cx, h * 0.16f), Offset(cx, h * 0.56f), 5f)
      val fruits =
        listOf(
          Offset(cx - r * 0.45f, h * 0.52f),
          Offset(cx + r * 0.45f, h * 0.52f),
          Offset(cx, h * 0.62f),
          Offset(cx - r * 0.25f, h * 0.76f),
          Offset(cx + r * 0.28f, h * 0.76f),
        )
      fruits.forEach { pt ->
        drawCircle(Color(0xFFD97706), radius = r * 0.28f, center = pt)
        drawCircle(Color(0xFFFDE68A), radius = r * 0.08f, center = Offset(pt.x - 4f, pt.y - 4f))
      }
      drawOval(Color(0xFF16A34A), Offset(cx + 4f, h * 0.14f), Size(r * 0.55f, r * 0.25f))
    }

    IllustrationKey.CAI_XENG -> {
      drawLine(
        Color(0xFF92400E),
        Offset(w * 0.78f, h * 0.2f),
        Offset(w * 0.38f, h * 0.6f),
        strokeWidth = 9f,
        cap = StrokeCap.Round,
      )
      val blade =
        Path().apply {
          moveTo(w * 0.24f, h * 0.54f)
          lineTo(w * 0.48f, h * 0.78f)
          lineTo(w * 0.22f, h * 0.84f)
          close()
        }
      drawPath(blade, color = Color(0xFF64748B))
      drawPath(blade, color = Color(0xFF334155), style = Stroke(3f))
    }

    IllustrationKey.NHA_RONG -> {
      val roof =
        Path().apply {
          moveTo(cx, h * 0.1f)
          lineTo(w * 0.82f, h * 0.58f)
          lineTo(w * 0.18f, h * 0.58f)
          close()
        }
      drawPath(roof, color = Color(0xFFB45309))
      drawRect(Color(0xFFD97706), Offset(w * 0.26f, h * 0.58f), Size(w * 0.48f, h * 0.18f))
      drawLine(Color(0xFF78350F), Offset(w * 0.32f, h * 0.76f), Offset(w * 0.32f, h * 0.88f), 6f)
      drawLine(Color(0xFF78350F), Offset(w * 0.68f, h * 0.76f), Offset(w * 0.68f, h * 0.88f), 6f)
      drawLine(Color(0xFF78350F), Offset(cx, h * 0.76f), Offset(cx, h * 0.88f), 6f)
    }

    IllustrationKey.BAN_THAN -> {
      // Two smiling friends side by side
      drawCircle(Color(0xFFFDBA74), r * 0.34f, Offset(w * 0.36f, h * 0.34f))
      drawCircle(Color(0xFFFDBA74), r * 0.34f, Offset(w * 0.64f, h * 0.34f))
      drawRoundRect(Color(0xFF2563EB), Offset(w * 0.24f, h * 0.5f), Size(w * 0.24f, h * 0.32f), CornerRadius(12f, 12f))
      drawRoundRect(Color(0xFF16A34A), Offset(w * 0.52f, h * 0.5f), Size(w * 0.24f, h * 0.32f), CornerRadius(12f, 12f))
      drawLine(Color(0xFFFDBA74), Offset(w * 0.44f, h * 0.58f), Offset(w * 0.56f, h * 0.58f), 7f, cap = StrokeCap.Round)
    }

    IllustrationKey.ONG, IllustrationKey.SOUND_VO_VO -> {
      // Bee
      drawOval(Color(0xFFDBEAFE), Offset(cx - r * 0.45f, h * 0.2f), Size(r * 0.5f, r * 0.35f))
      drawOval(Color(0xFFDBEAFE), Offset(cx, h * 0.2f), Size(r * 0.5f, r * 0.35f))
      drawOval(Color(0xFFFACC15), Offset(cx - r * 0.55f, cy - r * 0.1f), Size(r * 1.1f, r * 0.7f))
      drawLine(Color(0xFF1E293B), Offset(cx - r * 0.1f, cy - r * 0.08f), Offset(cx - r * 0.1f, cy + r * 0.58f), 6f)
      drawLine(Color(0xFF1E293B), Offset(cx + r * 0.22f, cy - r * 0.05f), Offset(cx + r * 0.22f, cy + r * 0.55f), 6f)
      drawCircle(Color(0xFF1E293B), r * 0.08f, Offset(cx - r * 0.38f, cy + r * 0.15f))
    }

    IllustrationKey.BUOM -> {
      drawOval(Color(0xFFF472B6), Offset(w * 0.16f, h * 0.22f), Size(w * 0.32f, h * 0.34f))
      drawOval(Color(0xFFF472B6), Offset(w * 0.52f, h * 0.22f), Size(w * 0.32f, h * 0.34f))
      drawOval(Color(0xFFFB7185), Offset(w * 0.22f, h * 0.5f), Size(w * 0.24f, h * 0.26f))
      drawOval(Color(0xFFFB7185), Offset(w * 0.54f, h * 0.5f), Size(w * 0.24f, h * 0.26f))
      drawRoundRect(Color(0xFF334155), Offset(cx - 4f, h * 0.24f), Size(8f, h * 0.52f), CornerRadius(4f, 4f))
    }

    IllustrationKey.CHIM -> {
      drawOval(Color(0xFF38BDF8), Offset(w * 0.25f, h * 0.38f), Size(w * 0.45f, h * 0.32f))
      drawCircle(Color(0xFF0284C7), r * 0.34f, Offset(w * 0.66f, h * 0.36f))
      val beak =
        Path().apply {
          moveTo(w * 0.78f, h * 0.34f)
          lineTo(w * 0.9f, h * 0.38f)
          lineTo(w * 0.78f, h * 0.42f)
          close()
        }
      drawPath(beak, Color(0xFFF59E0B))
      drawCircle(Color.White, 4f, Offset(w * 0.69f, h * 0.34f))
      drawLine(Color(0xFF92400E), Offset(w * 0.45f, h * 0.7f), Offset(w * 0.45f, h * 0.84f), 4f)
      drawLine(Color(0xFF92400E), Offset(w * 0.55f, h * 0.7f), Offset(w * 0.55f, h * 0.84f), 4f)
    }

    IllustrationKey.CA_CANH -> {
      val tail =
        Path().apply {
          moveTo(w * 0.3f, cy)
          lineTo(w * 0.14f, h * 0.3f)
          lineTo(w * 0.14f, h * 0.7f)
          close()
        }
      drawPath(tail, Color(0xFFFB923C))
      drawOval(Color(0xFFF97316), Offset(w * 0.28f, h * 0.33f), Size(w * 0.54f, h * 0.34f))
      drawCircle(Color.White, 5f, Offset(w * 0.7f, h * 0.46f))
      drawCircle(Color(0xFF93C5FD), 5f, Offset(w * 0.86f, h * 0.3f))
      drawCircle(Color(0xFF93C5FD), 3.5f, Offset(w * 0.9f, h * 0.2f))
    }

    IllustrationKey.MAY_CAY -> {
      drawRect(Color(0xFFDC2626), Offset(w * 0.22f, h * 0.42f), Size(w * 0.48f, h * 0.22f))
      drawRect(Color(0xFF93C5FD), Offset(w * 0.28f, h * 0.25f), Size(w * 0.22f, h * 0.18f))
      drawCircle(Color(0xFF1E293B), r * 0.45f, Offset(w * 0.32f, h * 0.68f))
      drawCircle(Color(0xFFFACC15), r * 0.2f, Offset(w * 0.32f, h * 0.68f))
      drawCircle(Color(0xFF1E293B), r * 0.26f, Offset(w * 0.68f, h * 0.72f))
    }

    IllustrationKey.MAY_NO -> {
      drawRoundRect(Color(0xFF475569), Offset(w * 0.2f, h * 0.3f), Size(w * 0.6f, h * 0.42f), CornerRadius(10f, 10f))
      drawCircle(Color(0xFFCBD5E1), r * 0.32f, Offset(w * 0.38f, h * 0.52f))
      drawRect(Color(0xFFEF4444), Offset(w * 0.54f, h * 0.38f), Size(w * 0.18f, h * 0.14f))
      drawRect(Color(0xFF1E293B), Offset(w * 0.28f, h * 0.2f), Size(w * 0.44f, h * 0.1f))
    }

    IllustrationKey.MAY_KHAU -> {
      drawRect(Color(0xFF92400E), Offset(w * 0.18f, h * 0.68f), Size(w * 0.64f, h * 0.1f))
      drawRect(Color(0xFF334155), Offset(w * 0.26f, h * 0.32f), Size(w * 0.48f, h * 0.14f))
      drawRect(Color(0xFF334155), Offset(w * 0.6f, h * 0.32f), Size(w * 0.14f, h * 0.36f))
      drawLine(Color(0xFF94A3B8), Offset(w * 0.32f, h * 0.46f), Offset(w * 0.32f, h * 0.66f), 4f)
    }

    IllustrationKey.MAY_TINH -> {
      drawRoundRect(Color(0xFF334155), Offset(w * 0.26f, h * 0.18f), Size(w * 0.48f, h * 0.64f), CornerRadius(12f, 12f))
      drawRect(Color(0xFFBAE6FD), Offset(w * 0.32f, h * 0.24f), Size(w * 0.36f, h * 0.16f))
      for (row in 0..2) {
        for (col in 0..2) {
          drawRoundRect(
            Color(0xFFE2E8F0),
            Offset(w * (0.33f + col * 0.12f), h * (0.46f + row * 0.11f)),
            Size(w * 0.09f, h * 0.08f),
            CornerRadius(3f, 3f),
          )
        }
      }
    }

    IllustrationKey.CHAY -> {
      drawCircle(Color(0xFFF59E0B), r * 0.24f, Offset(w * 0.52f, h * 0.24f))
      drawLine(Color(0xFF2563EB), Offset(w * 0.5f, h * 0.35f), Offset(w * 0.45f, h * 0.56f), 10f, StrokeCap.Round)
      drawLine(Color(0xFF1E293B), Offset(w * 0.45f, h * 0.56f), Offset(w * 0.26f, h * 0.78f), 7f, StrokeCap.Round)
      drawLine(Color(0xFF1E293B), Offset(w * 0.45f, h * 0.56f), Offset(w * 0.68f, h * 0.76f), 7f, StrokeCap.Round)
      drawLine(Color(0xFF94A3B8), Offset(w * 0.18f, h * 0.45f), Offset(w * 0.3f, h * 0.45f), 4f)
      drawLine(Color(0xFF94A3B8), Offset(w * 0.16f, h * 0.54f), Offset(w * 0.28f, h * 0.54f), 4f)
    }

    IllustrationKey.BAY -> {
      drawOval(Color(0xFF38BDF8), Offset(w * 0.2f, h * 0.42f), Size(w * 0.6f, h * 0.18f))
      val wing =
        Path().apply {
          moveTo(w * 0.42f, h * 0.44f)
          lineTo(w * 0.56f, h * 0.18f)
          lineTo(w * 0.64f, h * 0.44f)
          close()
        }
      drawPath(wing, Color(0xFF0284C7))
      val tail =
        Path().apply {
          moveTo(w * 0.22f, h * 0.46f)
          lineTo(w * 0.14f, h * 0.28f)
          lineTo(w * 0.3f, h * 0.44f)
          close()
        }
      drawPath(tail, Color(0xFFEF4444))
    }

    IllustrationKey.DI_BO -> {
      drawCircle(Color(0xFFFB923C), r * 0.24f, Offset(cx, h * 0.24f))
      drawLine(Color(0xFF16A34A), Offset(cx, h * 0.34f), Offset(cx, h * 0.58f), 10f, StrokeCap.Round)
      drawLine(Color(0xFF1E293B), Offset(cx, h * 0.58f), Offset(w * 0.38f, h * 0.82f), 7f, StrokeCap.Round)
      drawLine(Color(0xFF1E293B), Offset(cx, h * 0.58f), Offset(w * 0.62f, h * 0.82f), 7f, StrokeCap.Round)
    }

    IllustrationKey.DI_XE -> {
      drawCircle(Color(0xFF334155), r * 0.32f, Offset(w * 0.3f, h * 0.68f), style = Stroke(6f))
      drawCircle(Color(0xFF334155), r * 0.32f, Offset(w * 0.7f, h * 0.68f), style = Stroke(6f))
      drawLine(Color(0xFFEF4444), Offset(w * 0.3f, h * 0.68f), Offset(cx, h * 0.48f), 6f)
      drawLine(Color(0xFFEF4444), Offset(cx, h * 0.48f), Offset(w * 0.68f, h * 0.68f), 6f)
      drawCircle(Color(0xFFF59E0B), r * 0.2f, Offset(cx, h * 0.26f))
    }

    IllustrationKey.HO -> {
      drawOval(Color(0xFFF97316), Offset(w * 0.22f, h * 0.34f), Size(w * 0.56f, h * 0.42f))
      drawCircle(Color(0xFFEA580C), r * 0.38f, Offset(w * 0.68f, h * 0.4f))
      drawLine(Color(0xFF1E293B), Offset(w * 0.36f, h * 0.38f), Offset(w * 0.36f, h * 0.66f), 5f)
      drawLine(Color(0xFF1E293B), Offset(w * 0.48f, h * 0.38f), Offset(w * 0.48f, h * 0.66f), 5f)
      drawCircle(Color.White, 4f, Offset(w * 0.74f, h * 0.38f))
    }

    IllustrationKey.BAO -> {
      drawOval(Color(0xFFFBBF24), Offset(w * 0.22f, h * 0.36f), Size(w * 0.56f, h * 0.38f))
      drawCircle(Color(0xFFF59E0B), r * 0.32f, Offset(w * 0.7f, h * 0.38f))
      listOf(Offset(w * 0.34f, h * 0.48f), Offset(w * 0.46f, h * 0.56f), Offset(w * 0.54f, h * 0.44f)).forEach {
        drawCircle(Color(0xFF78350F), 5f, it)
      }
    }

    IllustrationKey.GAU -> {
      drawCircle(Color(0xFF78350F), r * 0.2f, Offset(w * 0.32f, h * 0.28f))
      drawCircle(Color(0xFF78350F), r * 0.2f, Offset(w * 0.68f, h * 0.28f))
      drawCircle(Color(0xFF92400E), r * 0.68f, Offset(cx, cy + 4f))
      drawCircle(Color(0xFFFDE68A), r * 0.26f, Offset(cx, cy + 14f))
      drawCircle(Color(0xFF1E293B), 5f, Offset(cx - r * 0.24f, cy - 4f))
      drawCircle(Color(0xFF1E293B), 5f, Offset(cx + r * 0.24f, cy - 4f))
    }

    IllustrationKey.HUOU, IllustrationKey.SUNG_HUOU -> {
      drawOval(Color(0xFFD97706), Offset(w * 0.26f, h * 0.48f), Size(w * 0.42f, h * 0.28f))
      drawCircle(Color(0xFFF59E0B), r * 0.3f, Offset(w * 0.66f, h * 0.4f))
      drawLine(Color(0xFF78350F), Offset(w * 0.64f, h * 0.3f), Offset(w * 0.56f, h * 0.14f), 4f)
      drawLine(Color(0xFF78350F), Offset(w * 0.7f, h * 0.3f), Offset(w * 0.8f, h * 0.14f), 4f)
      drawLine(Color(0xFF78350F), Offset(w * 0.6f, h * 0.22f), Offset(w * 0.52f, h * 0.2f), 3f)
      drawLine(Color(0xFF78350F), Offset(w * 0.75f, h * 0.22f), Offset(w * 0.84f, h * 0.2f), 3f)
    }

    IllustrationKey.NAI -> {
      drawOval(Color(0xFFEA580C), Offset(w * 0.26f, h * 0.48f), Size(w * 0.44f, h * 0.28f))
      drawCircle(Color(0xFFF97316), r * 0.28f, Offset(w * 0.68f, h * 0.36f))
      drawCircle(Color(0xFFFFEDD5), 4f, Offset(w * 0.4f, h * 0.56f))
      drawCircle(Color(0xFFFFEDD5), 4f, Offset(w * 0.5f, h * 0.6f))
    }

    IllustrationKey.VOI -> {
      drawCircle(Color(0xFF94A3B8), r * 0.65f, Offset(cx - 4f, cy))
      drawOval(Color(0xFFCBD5E1), Offset(w * 0.18f, h * 0.26f), Size(w * 0.24f, h * 0.4f))
      val trunk =
        Path().apply {
          moveTo(w * 0.68f, h * 0.48f)
          quadraticTo(w * 0.86f, h * 0.54f, w * 0.78f, h * 0.76f)
        }
      drawPath(trunk, Color(0xFF64748B), style = Stroke(10f, cap = StrokeCap.Round))
      drawCircle(Color(0xFF1E293B), 4f, Offset(w * 0.6f, h * 0.4f))
    }

    IllustrationKey.CAI_DIEU -> {
      val kite =
        Path().apply {
          moveTo(cx, h * 0.14f)
          lineTo(w * 0.76f, h * 0.44f)
          lineTo(cx, h * 0.72f)
          lineTo(w * 0.24f, h * 0.44f)
          close()
        }
      drawPath(kite, Color(0xFFEF4444))
      drawLine(Color(0xFFFEF08A), Offset(cx, h * 0.14f), Offset(cx, h * 0.72f), 3f)
      drawLine(Color(0xFFFEF08A), Offset(w * 0.24f, h * 0.44f), Offset(w * 0.76f, h * 0.44f), 3f)
      drawLine(Color(0xFF64748B), Offset(cx, h * 0.72f), Offset(w * 0.66f, h * 0.88f), 3f)
    }

    IllustrationKey.CAY_DAN -> {
      drawCircle(Color(0xFFD97706), r * 0.45f, Offset(w * 0.38f, h * 0.64f))
      drawCircle(Color(0xFF78350F), r * 0.16f, Offset(w * 0.38f, h * 0.64f))
      drawLine(Color(0xFF92400E), Offset(w * 0.46f, h * 0.54f), Offset(w * 0.78f, h * 0.22f), 9f, StrokeCap.Round)
    }

    IllustrationKey.DONG_HO -> {
      drawRect(Color(0xFF334155), Offset(cx - 10f, h * 0.12f), Size(20f, h * 0.76f))
      drawCircle(Color(0xFF2563EB), r * 0.62f, Offset(cx, cy))
      drawCircle(Color.White, r * 0.48f, Offset(cx, cy))
      drawLine(Color(0xFF1E293B), Offset(cx, cy), Offset(cx, cy - r * 0.34f), 4f, StrokeCap.Round)
      drawLine(Color(0xFFEF4444), Offset(cx, cy), Offset(cx + r * 0.26f, cy), 4f, StrokeCap.Round)
    }

    IllustrationKey.NGUA_VAN -> {
      drawOval(Color.White, Offset(w * 0.22f, h * 0.42f), Size(w * 0.5f, h * 0.3f))
      drawOval(Color.Black, Offset(w * 0.22f, h * 0.42f), Size(w * 0.5f, h * 0.3f), style = Stroke(3f))
      drawCircle(Color.White, r * 0.28f, Offset(w * 0.72f, h * 0.36f))
      drawCircle(Color.Black, r * 0.28f, Offset(w * 0.72f, h * 0.36f), style = Stroke(3f))
      drawLine(Color.Black, Offset(w * 0.35f, h * 0.44f), Offset(w * 0.35f, h * 0.7f), 5f)
      drawLine(Color.Black, Offset(w * 0.47f, h * 0.44f), Offset(w * 0.47f, h * 0.7f), 5f)
      drawLine(Color.Black, Offset(w * 0.58f, h * 0.44f), Offset(w * 0.58f, h * 0.7f), 5f)
    }

    IllustrationKey.POS_TOP_LEFT,
    IllustrationKey.POS_TOP_RIGHT,
    IllustrationKey.POS_BOTTOM_LEFT,
    IllustrationKey.POS_BOTTOM_RIGHT -> {
      drawLine(Color(0xFFCBD5E1), Offset(cx, h * 0.12f), Offset(cx, h * 0.88f), 3f)
      drawLine(Color(0xFFCBD5E1), Offset(w * 0.12f, cy), Offset(w * 0.88f, cy), 3f)
      val dotOffset =
        when (key) {
          IllustrationKey.POS_TOP_LEFT -> Offset(w * 0.3f, h * 0.3f)
          IllustrationKey.POS_TOP_RIGHT -> Offset(w * 0.7f, h * 0.3f)
          IllustrationKey.POS_BOTTOM_LEFT -> Offset(w * 0.3f, h * 0.7f)
          else -> Offset(w * 0.7f, h * 0.7f)
        }
      drawCircle(Color(0xFFE46016), r * 0.34f, dotOffset)
    }

    IllustrationKey.DEN_DIEN -> {
      drawRect(Color(0xFF334155), Offset(w * 0.32f, h * 0.74f), Size(w * 0.36f, h * 0.1f))
      drawLine(Color(0xFF475569), Offset(cx, h * 0.74f), Offset(w * 0.34f, h * 0.48f), 6f)
      drawLine(Color(0xFF475569), Offset(w * 0.34f, h * 0.48f), Offset(w * 0.56f, h * 0.28f), 6f)
      drawCircle(Color(0xFFFACC15), r * 0.32f, Offset(w * 0.62f, h * 0.32f))
    }

    IllustrationKey.CHUON_CHUON -> {
      drawLine(Color(0xFFEF4444), Offset(w * 0.24f, h * 0.56f), Offset(w * 0.76f, h * 0.44f), 7f, StrokeCap.Round)
      drawOval(Color(0xFFBAE6FD), Offset(w * 0.3f, h * 0.24f), Size(w * 0.38f, h * 0.14f))
      drawOval(Color(0xFFBAE6FD), Offset(w * 0.32f, h * 0.6f), Size(w * 0.36f, h * 0.14f))
    }

    IllustrationKey.CON_TOM -> {
      val body =
        Path().apply {
          moveTo(w * 0.72f, h * 0.32f)
          quadraticTo(w * 0.28f, h * 0.24f, w * 0.28f, h * 0.7f)
        }
      drawPath(body, Color(0xFFEA580C), style = Stroke(14f, cap = StrokeCap.Round))
      drawLine(Color(0xFF9A3412), Offset(w * 0.72f, h * 0.32f), Offset(w * 0.84f, h * 0.2f), 3f)
      drawLine(Color(0xFF9A3412), Offset(w * 0.72f, h * 0.32f), Offset(w * 0.86f, h * 0.42f), 3f)
    }

    IllustrationKey.GIO, IllustrationKey.SOUND_VU_VU -> {
      for (i in 0..2) {
        val y = h * (0.3f + i * 0.18f)
        drawLine(Color(0xFF38BDF8), Offset(w * 0.18f, y), Offset(w * 0.72f, y), 6f, StrokeCap.Round)
        drawCircle(Color(0xFF38BDF8), r * 0.18f, Offset(w * 0.72f, y - 6f), style = Stroke(5f))
      }
    }

    IllustrationKey.MAY -> {
      drawCircle(Color(0xFF93C5FD), r * 0.42f, Offset(w * 0.38f, h * 0.52f))
      drawCircle(Color(0xFFBAE6FD), r * 0.5f, Offset(cx, h * 0.44f))
      drawCircle(Color(0xFF93C5FD), r * 0.38f, Offset(w * 0.66f, h * 0.54f))
    }

    IllustrationKey.MUA -> {
      drawCircle(Color(0xFF64748B), r * 0.4f, Offset(cx, h * 0.34f))
      drawCircle(Color(0xFF64748B), r * 0.32f, Offset(w * 0.36f, h * 0.38f))
      drawCircle(Color(0xFF64748B), r * 0.32f, Offset(w * 0.64f, h * 0.38f))
      for (i in 0..3) {
        val x = w * (0.28f + i * 0.15f)
        drawLine(Color(0xFF2563EB), Offset(x, h * 0.56f), Offset(x - 6f, h * 0.78f), 4f, StrokeCap.Round)
      }
    }

    IllustrationKey.BAO_TO -> {
      drawLine(Color(0xFF78350F), Offset(w * 0.32f, h * 0.82f), Offset(w * 0.54f, h * 0.42f), 8f)
      drawCircle(Color(0xFF15803D), r * 0.42f, Offset(w * 0.62f, h * 0.36f))
      drawLine(Color(0xFF38BDF8), Offset(w * 0.16f, h * 0.24f), Offset(w * 0.78f, h * 0.24f), 5f)
    }

    IllustrationKey.LU_LUT -> {
      for (i in 0..2) {
        val y = h * (0.56f + i * 0.12f)
        drawLine(Color(0xFF0284C7), Offset(w * 0.16f, y), Offset(w * 0.84f, y), 6f, StrokeCap.Round)
      }
      drawRect(Color(0xFFEA580C), Offset(w * 0.36f, h * 0.36f), Size(w * 0.28f, h * 0.18f))
    }

    IllustrationKey.LA_SEN -> {
      drawCircle(Color(0xFF16A34A), r * 0.78f, Offset(cx, h * 0.48f))
      drawCircle(Color(0xFF86EFAC), r * 0.15f, Offset(cx, h * 0.48f))
      drawLine(Color(0xFF15803D), Offset(cx, h * 0.48f), Offset(cx, h * 0.88f), 6f)
    }

    IllustrationKey.BANH_TET -> {
      drawRoundRect(Color(0xFF15803D), Offset(w * 0.24f, h * 0.26f), Size(w * 0.22f, h * 0.52f), CornerRadius(12f, 12f))
      drawRoundRect(Color(0xFF16A34A), Offset(w * 0.54f, h * 0.26f), Size(w * 0.22f, h * 0.52f), CornerRadius(12f, 12f))
      drawLine(Color(0xFFFEF08A), Offset(w * 0.24f, h * 0.44f), Offset(w * 0.46f, h * 0.44f), 3f)
      drawLine(Color(0xFFFEF08A), Offset(w * 0.54f, h * 0.44f), Offset(w * 0.76f, h * 0.44f), 3f)
    }

    IllustrationKey.CHUOT_NHAT -> {
      drawOval(Color(0xFF94A3B8), Offset(w * 0.26f, h * 0.42f), Size(w * 0.46f, h * 0.34f))
      drawCircle(Color(0xFFCBD5E1), r * 0.22f, Offset(w * 0.64f, h * 0.32f))
      drawCircle(Color(0xFFF472B6), r * 0.08f, Offset(w * 0.74f, h * 0.56f))
      drawLine(Color(0xFFF472B6), Offset(w * 0.26f, h * 0.6f), Offset(w * 0.14f, h * 0.48f), 4f)
    }

    IllustrationKey.RUA_MAT -> {
      drawCircle(Color(0xFFFDBA74), r * 0.42f, Offset(cx, h * 0.36f))
      drawOval(Color(0xFF38BDF8), Offset(w * 0.24f, h * 0.62f), Size(w * 0.52f, h * 0.2f))
      drawCircle(Color(0xFFBAE6FD), 5f, Offset(w * 0.34f, h * 0.44f))
      drawCircle(Color(0xFFBAE6FD), 5f, Offset(w * 0.66f, h * 0.44f))
    }

    IllustrationKey.TRONG_CHIENG -> {
      drawCircle(Color(0xFFF59E0B), r * 0.38f, Offset(w * 0.34f, h * 0.34f))
      drawCircle(Color(0xFFB45309), r * 0.14f, Offset(w * 0.34f, h * 0.34f))
      drawRoundRect(Color(0xFFDC2626), Offset(w * 0.48f, h * 0.46f), Size(w * 0.32f, h * 0.34f), CornerRadius(10f, 10f))
    }

    IllustrationKey.NGON_UT -> {
      drawRoundRect(Color(0xFFFDBA74), Offset(w * 0.3f, h * 0.46f), Size(w * 0.34f, h * 0.34f), CornerRadius(14f, 14f))
      drawRoundRect(Color(0xFFFED7AA), Offset(w * 0.6f, h * 0.22f), Size(w * 0.12f, h * 0.34f), CornerRadius(8f, 8f))
    }

    IllustrationKey.EM_UT -> {
      drawCircle(Color(0xFFFDBA74), r * 0.3f, Offset(w * 0.36f, h * 0.34f))
      drawRect(Color(0xFFEC4899), Offset(w * 0.26f, h * 0.48f), Size(w * 0.2f, h * 0.32f))
      drawCircle(Color(0xFFFDBA74), r * 0.2f, Offset(w * 0.66f, h * 0.52f))
      drawRect(Color(0xFF38BDF8), Offset(w * 0.58f, h * 0.62f), Size(w * 0.16f, h * 0.2f))
    }

    IllustrationKey.SAU_ROT -> {
      drawCircle(Color(0xFFFACC15), r * 0.2f, Offset(w * 0.72f, h * 0.45f))
      drawCircle(Color(0xFFFACC15), r * 0.2f, Offset(w * 0.52f, h * 0.45f))
      drawCircle(Color(0xFFFB923C), r * 0.2f, Offset(w * 0.24f, h * 0.58f))
    }

    IllustrationKey.CON_SOC -> {
      val tail =
        Path().apply {
          moveTo(w * 0.36f, h * 0.68f)
          cubicTo(w * 0.14f, h * 0.5f, w * 0.22f, h * 0.18f, w * 0.46f, h * 0.28f)
        }
      drawPath(tail, Color(0xFFB45309), style = Stroke(14f, cap = StrokeCap.Round))
      drawOval(Color(0xFFD97706), Offset(w * 0.42f, h * 0.44f), Size(w * 0.32f, h * 0.34f))
      drawCircle(Color(0xFFD97706), r * 0.26f, Offset(w * 0.66f, h * 0.38f))
    }

    IllustrationKey.CUON_SACH -> {
      drawRoundRect(Color(0xFF2563EB), Offset(w * 0.26f, h * 0.18f), Size(w * 0.48f, h * 0.64f), CornerRadius(8f, 8f))
      drawRect(Color(0xFFFACC15), Offset(w * 0.34f, h * 0.28f), Size(w * 0.32f, h * 0.14f))
      drawRect(Color.White, Offset(w * 0.34f, h * 0.5f), Size(w * 0.32f, h * 0.22f))
    }

    IllustrationKey.TO_LICH -> {
      drawRoundRect(Color.White, Offset(w * 0.26f, h * 0.18f), Size(w * 0.48f, h * 0.64f), CornerRadius(8f, 8f))
      drawRect(Color(0xFFEF4444), Offset(w * 0.26f, h * 0.18f), Size(w * 0.48f, h * 0.16f))
      drawRoundRect(Color(0xFFCBD5E1), Offset(w * 0.26f, h * 0.18f), Size(w * 0.48f, h * 0.64f), style = Stroke(3f))
      drawCircle(Color(0xFF1E293B), r * 0.2f, Offset(cx, h * 0.56f))
    }

    IllustrationKey.BUT_CHI -> {
      drawLine(Color(0xFFFACC15), Offset(w * 0.24f, h * 0.76f), Offset(w * 0.72f, h * 0.28f), 14f, StrokeCap.Butt)
      drawLine(Color(0xFFEF4444), Offset(w * 0.72f, h * 0.28f), Offset(w * 0.78f, h * 0.22f), 14f, StrokeCap.Round)
      drawLine(Color(0xFF1E293B), Offset(w * 0.24f, h * 0.76f), Offset(w * 0.16f, h * 0.84f), 5f, StrokeCap.Round)
    }

    IllustrationKey.SOUND_U_U -> {
      drawCircle(Color(0xFF64748B), r * 0.6f, Offset(cx, h * 0.56f))
      drawCircle(Color(0xFFCBD5E1), r * 0.2f, Offset(cx, h * 0.56f))
      drawLine(Color(0xFF78350F), Offset(cx, h * 0.56f), Offset(w * 0.82f, h * 0.32f), 6f, StrokeCap.Round)
    }

    IllustrationKey.SOUND_RO_RO -> {
      drawCircle(Color(0xFF92400E), r * 0.58f, Offset(cx, cy), style = Stroke(6f))
      for (i in 0..5) {
        val angle = (i * 60.0) * Math.PI / 180.0
        drawLine(
          Color(0xFFB45309),
          Offset(cx, cy),
          Offset(cx + (r * 0.58f * cos(angle)).toFloat(), cy + (r * 0.58f * sin(angle)).toFloat()),
          3f,
        )
      }
    }

    IllustrationKey.SOUND_TU_TU -> {
      drawRect(Color(0xFF1E293B), Offset(w * 0.22f, h * 0.42f), Size(w * 0.56f, h * 0.28f))
      drawRect(Color(0xFFDC2626), Offset(w * 0.28f, h * 0.26f), Size(w * 0.16f, h * 0.16f))
      drawCircle(Color(0xFFCBD5E1), r * 0.18f, Offset(w * 0.34f, h * 0.16f))
      drawCircle(Color(0xFF64748B), r * 0.2f, Offset(w * 0.34f, h * 0.74f))
      drawCircle(Color(0xFF64748B), r * 0.2f, Offset(w * 0.66f, h * 0.74f))
    }
  }
}
