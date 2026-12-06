package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.media.PlaybackParams
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin
import kotlin.random.Random

/**
 * 100% offline synthesized sound engine for Magic Pencil World.
 *
 * Motion-driven coloring audio:
 * - Pencil-on-paper sound plays ONLY while the pencil is actively moving and stops
 *   automatically (~110ms) the instant the finger pauses or lifts.
 * - Playback speed & volume gently respond to how fast the child moves the pencil.
 * - Cheerful completion melody + applause plays ONLY once when the entire picture completes.
 */
class SoundEffectsManager {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val scribbleLock = Any()
    private var scribbleTrack: AudioTrack? = null
    private var isScribblePlaying = false
    private var stopMotionJob: Job? = null
    private val scribblePcm: ShortArray by lazy { synthesizePencilScribbleLoop() }

    @Volatile
    var soundEnabled: Boolean = true
        set(value) {
            field = value
            if (!value) stopScribbleSound()
        }

    /**
     * Triggered only on actual pencil movement; adjusts sound pitch/volume to motion speed
     * and auto-pauses immediately if finger stops moving.
     */
    fun onPencilMoved(distanceNormalized: Float) {
        if (!soundEnabled) return
        if (distanceNormalized < 1.5f) return

        // Map movement speed (normalized units per frame) to natural volume & playback pitch
        val speedFactor = (distanceNormalized / 28f).coerceIn(0.25f, 1.0f)
        val volume = (0.35f + speedFactor * 0.65f).coerceIn(0.35f, 1.0f)
        val rate = (0.85f + speedFactor * 0.45f).coerceIn(0.85f, 1.35f)

        synchronized(scribbleLock) {
            try {
                val track = scribbleTrack ?: createScribbleTrack().also { scribbleTrack = it }
                if (track != null && track.state == AudioTrack.STATE_INITIALIZED) {
                    track.setVolume(volume)
                    runCatching {
                        track.playbackParams = PlaybackParams().setSpeed(rate)
                    }
                    if (!isScribblePlaying) {
                        track.play()
                        isScribblePlaying = true
                    }
                }
            } catch (_: Exception) {
                isScribblePlaying = false
            }
        }

        // Auto-stop sound immediately if the finger stops moving for >115ms
        stopMotionJob?.cancel()
        stopMotionJob = scope.launch {
            delay(115L)
            stopScribbleSound()
        }
    }

    fun stopScribbleSound() {
        stopMotionJob?.cancel()
        stopMotionJob = null
        synchronized(scribbleLock) {
            if (!isScribblePlaying) return
            try {
                scribbleTrack?.pause()
                scribbleTrack?.setPlaybackHeadPosition(0)
            } catch (_: Exception) {
            } finally {
                isScribblePlaying = false
            }
        }
    }

    fun release() {
        stopMotionJob?.cancel()
        synchronized(scribbleLock) {
            try {
                scribbleTrack?.stop()
                scribbleTrack?.release()
            } catch (_: Exception) {
            } finally {
                scribbleTrack = null
                isScribblePlaying = false
            }
        }
    }

    fun playPencilSelectPop() {
        if (!soundEnabled) return
        scope.launch {
            playOneShotPcm(synthesizePop(freqHz = 680.0, durationSec = 0.075, gain = 0.38))
        }
    }

    fun playRegionSparkle() {
        if (!soundEnabled) return
        scope.launch {
            playOneShotPcm(synthesizeTwoNoteChime(587.33, 880.0))
        }
    }

    fun playCompletionCelebration() {
        stopScribbleSound()
        if (!soundEnabled) return
        scope.launch {
            playOneShotPcm(synthesizeCompletionMelodyAndApplause())
        }
    }

    fun playDailyGiftChime() {
        if (!soundEnabled) return
        scope.launch {
            playOneShotPcm(synthesizeTwoNoteChime(523.25, 1046.50))
        }
    }

    private fun createScribbleTrack(): AudioTrack? {
        return try {
            val sampleRate = 22050
            val pcm = scribblePcm
            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(pcm.size * 2)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()
            track.write(pcm, 0, pcm.size)
            track.setLoopPoints(0, pcm.size, -1)
            track
        } catch (_: Exception) {
            null
        }
    }

    /**
     * Synthesizes a smooth, continuous warm colored-pencil-on-paper grain loop
     * whose speed & volume modulate cleanly with finger velocity.
     */
    private fun synthesizePencilScribbleLoop(): ShortArray {
        val sampleRate = 22050
        val count = (sampleRate * 0.45).toInt()
        val samples = ShortArray(count)
        val rng = Random(77)
        var lp1 = 0.0
        var lp2 = 0.0
        for (i in 0 until count) {
            val t = i.toDouble() / sampleRate
            val subtleRipple = 0.72 + 0.28 * sin(2.0 * PI * 8.9 * t)
            val edgeFade = when {
                i < 350 -> i / 350.0
                i > count - 350 -> (count - i) / 350.0
                else -> 1.0
            }
            val white = rng.nextDouble(-1.0, 1.0)
            lp1 += 0.36 * (white - lp1)
            lp2 += 0.09 * (lp1 - lp2)
            val paperGrain = (lp1 - lp2) * 0.72
            val warmWood = sin(2.0 * PI * 340.0 * t) * 0.03
            val v = (paperGrain + warmWood) * subtleRipple * edgeFade * 0.62
            samples[i] = (v.coerceIn(-0.92, 0.92) * Short.MAX_VALUE).toInt().toShort()
        }
        return samples
    }

    private fun synthesizePop(freqHz: Double, durationSec: Double, gain: Double): ShortArray {
        val sampleRate = 22050
        val count = (sampleRate * durationSec).toInt()
        val samples = ShortArray(count)
        for (i in 0 until count) {
            val t = i.toDouble() / sampleRate
            val env = exp(-t * 38.0)
            val pitchSweep = freqHz * (1.0 + 0.35 * t / durationSec)
            val v = sin(2.0 * PI * pitchSweep * t) * env * gain
            samples[i] = (v * Short.MAX_VALUE).toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return samples
    }

    private fun synthesizeTwoNoteChime(f1: Double, f2: Double): ShortArray {
        val sampleRate = 22050
        val dur = 0.34
        val count = (sampleRate * dur).toInt()
        val samples = ShortArray(count)
        for (i in 0 until count) {
            val t = i.toDouble() / sampleRate
            val freq = if (t < 0.12) f1 else f2
            val localT = if (t < 0.12) t else (t - 0.12)
            val env = exp(-localT * 11.0) * 0.38
            val wave = sin(2.0 * PI * freq * t) + 0.3 * sin(2.0 * PI * freq * 2.0 * t)
            samples[i] = (wave * env * Short.MAX_VALUE).toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return samples
    }

    private fun synthesizeCompletionMelodyAndApplause(): ShortArray {
        val sampleRate = 22050
        val totalSec = 2.65
        val totalSamples = (sampleRate * totalSec).toInt()
        val mix = DoubleArray(totalSamples)

        val notes = listOf(
            Triple(0.00, 523.25, 0.22),
            Triple(0.16, 659.25, 0.22),
            Triple(0.32, 783.99, 0.22),
            Triple(0.48, 1046.50, 0.36),
            Triple(0.76, 783.99, 0.22),
            Triple(0.94, 1046.50, 0.65),
            Triple(0.94, 659.25, 0.65),
            Triple(0.94, 523.25, 0.65),
            Triple(1.18, 1318.51, 0.45),
            Triple(1.36, 1567.98, 0.55)
        )

        for ((startSec, freq, durSec) in notes) {
            val startIdx = (startSec * sampleRate).toInt()
            val len = (durSec * sampleRate).toInt()
            for (k in 0 until len) {
                val idx = startIdx + k
                if (idx >= totalSamples) break
                val t = k.toDouble() / sampleRate
                val attack = (t / 0.012).coerceAtMost(1.0)
                val decay = exp(-t * 5.0)
                val env = attack * decay * 0.30
                val tone = sin(2.0 * PI * freq * t) +
                    0.35 * sin(2.0 * PI * freq * 2.0 * t) * exp(-t * 9.0) +
                    0.12 * sin(2.0 * PI * freq * 3.0 * t) * exp(-t * 14.0)
                mix[idx] += tone * env
            }
        }

        val clapStart = (1.15 * sampleRate).toInt()
        val clapEnd = (2.55 * sampleRate).toInt().coerceAtMost(totalSamples)
        val rng = Random(42)
        var lp = 0.0
        for (i in clapStart until clapEnd) {
            val t = (i - clapStart).toDouble() / sampleRate
            val globalFade = (t / 0.15).coerceAtMost(1.0) * ((1.4 - t) / 0.35).coerceIn(0.0, 1.0)
            val rhythm = 0.55 + 0.45 * sin(2.0 * PI * 6.5 * t) * sin(2.0 * PI * 4.2 * t)
            val white = rng.nextDouble(-1.0, 1.0)
            lp += 0.22 * (white - lp)
            val clapSample = (white - lp * 0.65) * globalFade * rhythm * 0.20
            mix[i] += clapSample
        }

        val pcm = ShortArray(totalSamples)
        for (i in 0 until totalSamples) {
            pcm[i] = (mix[i].coerceIn(-0.95, 0.95) * Short.MAX_VALUE).toInt().toShort()
        }
        return pcm
    }

    private fun playOneShotPcm(samples: ShortArray) {
        try {
            val sampleRate = 22050
            val minBuf = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            )
            val byteSize = maxOf(minBuf, samples.size * 2)
            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(byteSize)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            track.write(samples, 0, samples.size)
            track.play()
            val durationMs = (samples.size * 1000L / sampleRate) + 120L
            Thread.sleep(durationMs)
            track.stop()
            track.release()
        } catch (_: Exception) {
        }
    }
}
