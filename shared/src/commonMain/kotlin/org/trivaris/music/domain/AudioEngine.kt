package org.trivaris.music.domain

interface AudioEngine {
    fun play(path: String)
    fun pause()
    fun resume()
}