package com.goraqt.ui.activities

import android.net.Uri
import android.os.Bundle
import android.view.MotionEvent
import androidx.activity.OnBackPressedCallback
import androidx.databinding.DataBindingUtil
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityVideoPlayerBinding

class VideoPlayerActivity : BaseActivity() {

    private lateinit var exoPlayer: ExoPlayer
    lateinit var binding: ActivityVideoPlayerBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_video_player
        )

        initializePlayer()
    }

    private fun initializePlayer() {
        exoPlayer = ExoPlayer.Builder(this).build()
        binding.playerView.player = exoPlayer

        val rawVideoUri = Uri.parse("android.resource://$packageName/${R.raw.go_racket_video}")
        val mediaItem = MediaItem.fromUri(rawVideoUri)
        exoPlayer.setMediaItem(mediaItem)
        exoPlayer.prepare()
        exoPlayer.playWhenReady = true
        exoPlayer.repeatMode = Player.REPEAT_MODE_ALL
        binding.playerView.setOnTouchListener { _, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                releasePlayer()
                finish()
            }
            false
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                releasePlayer()
                finish()
            }
        })
    }

    private fun releasePlayer() {
        if (::exoPlayer.isInitialized) {
            exoPlayer.stop()
            exoPlayer.release()
        }
    }
}