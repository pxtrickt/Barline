package com.example.barline.extras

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



}
