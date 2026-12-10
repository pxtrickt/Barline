package com.example.Barline.ui.components

import android.content.Context
import android.media.MediaPlayer
import com.example.Barline.R

object SoundPlayer {
    fun playButton(context: Context) {
        val buttonSound: MediaPlayer? = MediaPlayer.create(context, R.raw.button)
        buttonSound?.setOnCompletionListener { mp ->
            mp.release()
        }
        buttonSound?.start()
    }

    fun playRadio(context: Context) {
        val animalTrack: MediaPlayer? = MediaPlayer.create(context, R.raw.animal)
        val outroTrack: MediaPlayer? = MediaPlayer.create(context, R.raw.outro)

        animalTrack?.setOnCompletionListener { mp ->
            mp.release()
        }

        animalTrack?.start()
    }
}
