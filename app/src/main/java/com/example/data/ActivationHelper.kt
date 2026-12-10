package com.example.data

import java.security.SecureRandom
import java.util.Locale

object ActivationHelper {
  private const val CHARSET = "abcdefghijklmnopqrstuvwxyz0123456789"
  private val random = SecureRandom()
  private val giftCodes = setOf("TEST01", "TEST02")

  fun generateDeviceCode(): String {
    return buildString(6) {
      repeat(6) {
        append(CHARSET[random.nextInt(CHARSET.length)])
      }
    }
  }

  fun expectedActivationCode(deviceCode: String): String {
    return deviceCode.trim().reversed().uppercase(Locale.ROOT)
  }

  fun isValidActivationCode(input: String, deviceCode: String): Boolean {
    val normalized = input.trim().uppercase(Locale.ROOT)
    if (normalized.isEmpty()) return false
    if (normalized in giftCodes) return true
    if (deviceCode.isBlank()) return false
    return normalized == expectedActivationCode(deviceCode)
  }

  fun buildVietQrUrl(deviceCode: String): String {
    return "https://img.vietqr.io/image/SHB-0775772928-compact2.png?amount=15000&addInfo=$deviceCode&accountName=VU%20NHU%20NGOC%20QUYNH"
  }
}
