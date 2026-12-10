package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.SubcomposeAsyncImage
import com.example.data.ActivationHelper
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectSurface
import com.example.ui.theme.LeafSecondary
import com.example.ui.theme.MarigoldPrimary
import com.example.ui.theme.WrongCoral
import com.example.ui.theme.WrongSurface

@Composable
fun UnlockPackageDialog(
  deviceCode: String,
  isUnlocked: Boolean,
  onTryActivate: (String) -> Boolean,
  onDismiss: () -> Unit,
) {
  val clipboardManager = LocalClipboardManager.current
  var activationInput by remember { mutableStateOf("") }
  var errorMessage by remember { mutableStateOf<String?>(null) }
  var copiedDeviceCode by remember { mutableStateOf(false) }
  var justActivated by remember { mutableStateOf(false) }

  val effectiveDeviceCode = deviceCode.ifBlank { "tv1a01" }
  val qrUrl = remember(effectiveDeviceCode) { ActivationHelper.buildVietQrUrl(effectiveDeviceCode) }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Card(
      shape = RoundedCornerShape(26.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      modifier =
        Modifier
          .padding(horizontal = 16.dp, vertical = 20.dp)
          .widthIn(max = 520.dp)
          .fillMaxWidth()
          .testTag("unlock_modal_dialog"),
    ) {
      Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        // Header Row
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "Mở khóa trọn bộ 25 đề thi",
              style = MaterialTheme.typography.headlineSmall,
              color = MaterialTheme.colorScheme.primary,
            )
            Text(
              text = "Thanh toán 1 lần duy nhất 15.000đ • Dùng vĩnh viễn",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          IconButton(onClick = onDismiss, modifier = Modifier.testTag("close_unlock_modal")) {
            Icon(Icons.Rounded.Close, contentDescription = "Đóng")
          }
        }

        // Prominent Red Browser Warning
        Surface(
          shape = RoundedCornerShape(16.dp),
          color = WrongSurface,
          border = BorderStroke(1.5.dp, WrongCoral),
          modifier = Modifier.fillMaxWidth().testTag("browser_warning_banner"),
        ) {
          Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.Top,
          ) {
            Icon(
              imageVector = Icons.Rounded.WarningAmber,
              contentDescription = "Cảnh báo trình duyệt",
              tint = WrongCoral,
              modifier = Modifier.size(22.dp),
            )
            Text(
              text =
                "Lưu ý quan trọng: Nếu bạn mở link từ Facebook hoặc TikTok, vui lòng bấm dấu 3 chấm (...) ở góc màn hình và chọn 'Mở bằng trình duyệt' (Safari / Chrome) trước khi thanh toán để không bị mất mã kích hoạt",
              style = MaterialTheme.typography.bodySmall,
              fontWeight = FontWeight.SemiBold,
              color = Color(0xFF991B1B),
            )
          }
        }

        if (isUnlocked || justActivated) {
          Surface(
            shape = RoundedCornerShape(16.dp),
            color = CorrectSurface,
            border = BorderStroke(1.5.dp, CorrectGreen),
            modifier = Modifier.fillMaxWidth().testTag("unlocked_status_banner"),
          ) {
            Row(
              modifier = Modifier.padding(14.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = null,
                tint = CorrectGreen,
              )
              Text(
                text = "Đã mở khóa vĩnh viễn toàn bộ 25 đề thi! Bé có thể làm mọi đề ngay bây giờ.",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF14532D),
              )
            }
          }
        }

        // Device Code Card + Copy Button
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Column {
              Text(
                text = "Mã Thiết Bị của bạn",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
              )
              Text(
                text = effectiveDeviceCode,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.testTag("device_code_text"),
              )
            }
            OutlinedButton(
              onClick = {
                clipboardManager.setText(AnnotatedString(effectiveDeviceCode))
                copiedDeviceCode = true
              },
              shape = RoundedCornerShape(12.dp),
              modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("copy_device_code_button"),
            ) {
              Icon(
                imageVector = if (copiedDeviceCode) Icons.Rounded.CheckCircle else Icons.Rounded.ContentCopy,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(if (copiedDeviceCode) "Đã copy" else "Copy mã")
            }
          }
        }

        // VietQR Image
        Box(
          modifier =
            Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(18.dp))
              .background(Color.White)
              .padding(10.dp),
          contentAlignment = Alignment.Center,
        ) {
          SubcomposeAsyncImage(
            model = qrUrl,
            contentDescription = "Mã VietQR chuyển khoản 15.000đ nội dung $effectiveDeviceCode",
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxWidth().height(235.dp).testTag("vietqr_image"),
            loading = {
              Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
              ) {
                CircularProgressIndicator(modifier = Modifier.size(32.dp))
                Spacer(modifier = Modifier.height(8.dp))
                Text("Đang tải mã VietQR...", style = MaterialTheme.typography.bodySmall)
              }
            },
            error = {
              Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(12.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.QrCode2,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(48.dp),
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                  text = "Không tải được ảnh QR (kiểm tra mạng). Quý phụ huynh có thể chuyển khoản thủ công theo thông tin bên dưới.",
                  style = MaterialTheme.typography.bodySmall,
                  textAlign = TextAlign.Center,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            },
          )
        }

        // Bank Transfer Details
        Surface(
          shape = RoundedCornerShape(16.dp),
          color = MaterialTheme.colorScheme.surfaceVariant,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Text(
              text = "Thông tin chuyển khoản",
              style = MaterialTheme.typography.titleSmall,
              color = MaterialTheme.colorScheme.primary,
            )
            TransferInfoLine("Ngân hàng:", "SHB")
            TransferInfoLine("STK:", "0775772928")
            TransferInfoLine("Chủ TK:", "VU NHU NGOC QUYNH")
            TransferInfoLine("Số tiền:", "15.000đ")
            TransferInfoLine("Nội dung:", effectiveDeviceCode)
          }
        }

        // Activation Code Input & Confirm Button
        if (!isUnlocked && !justActivated) {
          OutlinedTextField(
            value = activationInput,
            onValueChange = {
              activationInput = it
              errorMessage = null
            },
            label = { Text("Mã Kích Hoạt") },
            placeholder = { Text("Nhập mã kích hoạt (VD: TEST01)") },
            singleLine = true,
            isError = errorMessage != null,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth().testTag("activation_code_input"),
          )

          if (errorMessage != null) {
            Text(
              text = errorMessage!!,
              style = MaterialTheme.typography.bodySmall,
              color = WrongCoral,
              fontWeight = FontWeight.SemiBold,
              modifier = Modifier.testTag("activation_error_text"),
            )
          }

          Button(
            onClick = {
              val success = onTryActivate(activationInput)
              if (success) {
                justActivated = true
                errorMessage = null
                onDismiss()
              } else {
                errorMessage = "Mã kích hoạt chưa đúng. Vui lòng kiểm tra lại!"
              }
            },
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = LeafSecondary),
            modifier =
              Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 50.dp)
                .testTag("confirm_activation_button"),
          ) {
            Icon(Icons.Rounded.LockOpen, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Xác nhận mở khóa", fontWeight = FontWeight.Bold)
          }
        } else {
          Button(
            onClick = onDismiss,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MarigoldPrimary),
            modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp),
          ) {
            Text("Bắt đầu làm bài ngay")
          }
        }
      }
    }
  }
}

@Composable
private fun TransferInfoLine(label: String, value: String) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Text(
      text = value,
      style = MaterialTheme.typography.bodySmall,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.onSurface,
    )
  }
}
