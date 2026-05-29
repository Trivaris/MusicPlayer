package org.trivaris.music.data

import org.trivaris.music.domain.AudioEngine
import java.io.File
import java.io.InputStream
import java.io.BufferedInputStream
import javax.sound.sampled.AudioSystem
import javax.sound.sampled.Clip
import javax.sound.sampled.LineListener
import javax.sound.sampled.AudioInputStream
import javax.sound.sampled.DataLine
import javax.sound.sampled.SourceDataLine
import javax.sound.sampled.AudioFormat

actual class WavAudioEngine : AudioEngine {
    private var audioStream: AudioInputStream? = null
    private var clip: Clip? = null

    actual override fun play(path: String) {
        if (clip?.isOpen == true) {
            clip?.stop()
            clip?.close()
            audioStream?.close();
        }

        val inputStream = this::class.java.getResourceAsStream(path) ?: throw IllegalArgumentException("File not found: ${path}")
        val bufferedInput = BufferedInputStream(inputStream)
        val audioStream = AudioSystem.getAudioInputStream(bufferedInput)

        clip = AudioSystem.getClip()

        clip?.open(audioStream)
        clip?.start()
    }

    actual override fun pause() {
        if (clip?.isOpen == true) {
            clip?.stop()
        }
    }

    actual override fun resume() {
        if (clip?.isOpen == true) {
            clip?.start()
        }
    }
}
