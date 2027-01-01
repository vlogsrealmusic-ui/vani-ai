package com.vaniai.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity

class IntroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val resId = resources.getIdentifier("entry_video", "raw", packageName)
        if (resId != 0) {
            val videoView = VideoView(this)
            setContentView(videoView)
            videoView.setVideoURI(Uri.parse("android.resource://$packageName/$resId"))
            videoView.setOnCompletionListener { openMain() }
            videoView.setOnErrorListener { _, _, _ -> openMain(); true }
            videoView.start()
        } else {
            openMain()
        }
    }
    private fun openMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
