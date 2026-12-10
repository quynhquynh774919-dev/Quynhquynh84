package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

class VietnameseSpeaker(context: Context) {
  private var tts: TextToSpeech? = null
  var isReady by mutableStateOf(false)
    private set

  var speechRate by mutableStateOf(0.75f)

  init {
    tts =
      TextToSpeech(context.applicationContext) { status ->
        if (status == TextToSpeech.SUCCESS) {
          val viLocale = Locale.forLanguageTag("vi-VN")
          val res = tts?.setLanguage(viLocale)
          isReady =
            res != TextToSpeech.LANG_MISSING_DATA && res != TextToSpeech.LANG_NOT_SUPPORTED
          if (!isReady) {
            // Still allow speaking with default engine locale as fallback
            isReady = true
          }
        }
      }
  }

  fun speak(text: String) {
    val engine = tts ?: return
    engine.setSpeechRate(speechRate)
    engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "tv1_${text.hashCode()}")
  }

  fun shutdown() {
    tts?.stop()
    tts?.shutdown()
    tts = null
  }
}

@Composable
fun rememberVietnameseSpeaker(slowMode: Boolean): VietnameseSpeaker {
  val context = LocalContext.current
  val speaker = remember { VietnameseSpeaker(context) }
  speaker.speechRate = if (slowMode) 0.72f else 0.96f
  DisposableEffect(speaker) { onDispose { speaker.shutdown() } }
  return speaker
}
