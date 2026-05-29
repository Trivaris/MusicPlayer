package org.trivaris.music.domain

sealed interface PlaybackState {
    data object Idle: PlaybackState
    data class Playing(val song: Song): PlaybackState
    data class Paused(val song: Song): PlaybackState
}