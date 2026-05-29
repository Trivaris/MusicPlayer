package org.trivaris.music.domain

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PlaybackController(
    private val engine: AudioEngine,
) {
    private val _playbackState = MutableStateFlow<PlaybackState>(PlaybackState.Idle)
    val playbackState: StateFlow<PlaybackState> = _playbackState.asStateFlow()

    private val _progressState = MutableStateFlow(0)
    val progressState = _progressState.asStateFlow()

    fun play(song: Song) {
        _playbackState.value = PlaybackState.Playing(song)
        _progressState.value = 0
        engine.play(song.path)
    }

    fun pause() {
        engine.pause()
        val curState: PlaybackState = playbackState.value
        if (curState is PlaybackState.Playing) {
            _playbackState.value = PlaybackState.Paused(curState.song)
            engine.pause()
        }
    }

    fun resume() {
        val curState: PlaybackState = playbackState.value
        if (curState is PlaybackState.Paused) {
            _playbackState.value = PlaybackState.Playing(curState.song)
            engine.resume()
        }
    }
}
