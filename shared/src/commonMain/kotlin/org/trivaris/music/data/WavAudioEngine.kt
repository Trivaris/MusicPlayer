package org.trivaris.music.data

import org.trivaris.music.domain.AudioEngine

expect class WavAudioEngine(): AudioEngine {
    override fun play(path: String)
    override fun pause()
    override fun resume()
}