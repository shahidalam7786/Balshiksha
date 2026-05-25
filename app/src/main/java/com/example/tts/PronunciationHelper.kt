package com.example.tts

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.Locale

class PronunciationHelper(context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = TextToSpeech(context.applicationContext, this)
    private var isReady = false

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale.US)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.e("PronunciationHelper", "Language is not supported or missing data")
            } else {
                isReady = true
                // Make it sound slightly high-pitched and cute for children!
                tts?.setPitch(1.3f)
                tts?.setSpeechRate(0.85f) // slightly slower for clear hearing
                Log.d("PronunciationHelper", "TTS Initialization Successful!")
            }
        } else {
            Log.e("PronunciationHelper", "TTS Initialization Failed")
        }
    }

    fun speak(text: String) {
        if (isReady && tts != null) {
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "BAL_SHIKSHA_TTS")
        }
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
