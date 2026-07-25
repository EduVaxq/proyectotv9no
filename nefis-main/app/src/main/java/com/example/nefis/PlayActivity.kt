package com.example.nefis

import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.widget.MediaController
import androidx.fragment.app.FragmentActivity

class PlayActivity : FragmentActivity() {

    companion object {
        const val MOVIE_EXTRA = "extra:movie"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_play)

        val videoView = findViewById<AspectRatioVideoView>(R.id.videoView)
        val video: Video? = intent.getParcelableExtra(MOVIE_EXTRA)

        val path = if (video != null) {
            "android.resource://$packageName/${video.video}"
        } else {
            ""
        }

        val mediaController = MediaController(this)
        mediaController.setAnchorView(videoView)
        videoView.setMediaController(mediaController)

        videoView.setOnPreparedListener { mp ->
            videoView.setVideoSize(mp.videoWidth, mp.videoHeight)
            mp.setVideoScalingMode(MediaPlayer.VIDEO_SCALING_MODE_SCALE_TO_FIT)
            videoView.start()
        }

        videoView.setVideoURI(Uri.parse(path))
        videoView.requestFocus()
    }
}
