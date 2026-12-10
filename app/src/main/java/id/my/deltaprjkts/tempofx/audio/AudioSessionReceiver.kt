package id.my.deltapjkts.tempofx

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.audiofx.AudioEffect
import android.util.Log

/**
 * Receives OPEN/CLOSE_AUDIO_EFFECT_CONTROL_SESSION broadcasts that well-behaved players send.
 * Stub for now — will hand session IDs to the effect engine once it exists.
 */
class AudioSessionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val sessionId = intent.getIntExtra(AudioEffect.EXTRA_AUDIO_SESSION, AudioEffect.ERROR)
        val pkg = intent.getStringExtra(AudioEffect.EXTRA_PACKAGE_NAME)
        Log.d(TAG, "${intent.action} session=$sessionId pkg=$pkg")
    }

    private companion object {
        const val TAG = "TempoFX/Session"
    }
}
