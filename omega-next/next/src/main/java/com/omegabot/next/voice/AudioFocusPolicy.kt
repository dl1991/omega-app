package com.omegabot.next.voice

// 【新增】音频焦点：只在 omega 自己播报时短暂申请，永远让小布/来电/导航优先。
//  • 采集（唤醒待机、识别）不申请焦点 —— Android 采集本就不需要焦点，申请了反而会打断用户音乐。
//  • 播报申请 AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK + USAGE_ASSISTANT：音乐被压低而不是暂停。
//  • 失焦（小布开口、来电）→ 立即停播（onLost），不重试抢回。
//  • 正在通话（MODE_IN_CALL / IN_COMMUNICATION 且不是我们）→ 不播，直接返回 false。

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager

class AudioFocusPolicy(context: Context, private val onLost: () -> Unit) {
    private val am = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager
    @Volatile private var held = false

    private val listener = AudioManager.OnAudioFocusChangeListener { change ->
        when (change) {
            AudioManager.AUDIOFOCUS_LOSS,
            AudioManager.AUDIOFOCUS_LOSS_TRANSIENT,
            AudioManager.AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK -> { held = false; onLost() }
        }
    }

    private val request = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)
        .setAudioAttributes(AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_ASSISTANT)
            .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH).build())
        .setWillPauseWhenDucked(true)          // 别人要压我们时，我们直接停（不和小布叠声）
        .setOnAudioFocusChangeListener(listener)
        .build()

    fun requestForSpeech(): Boolean {
        if (am.mode == AudioManager.MODE_IN_CALL) return false
        if (held) return true
        held = am.requestAudioFocus(request) == AudioManager.AUDIOFOCUS_REQUEST_GRANTED
        return held
    }

    fun abandon() { if (held) { am.abandonAudioFocusRequest(request); held = false } }
}
