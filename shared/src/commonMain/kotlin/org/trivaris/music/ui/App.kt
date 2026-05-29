package org.trivaris.music.ui

import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import org.trivaris.music.data.MockLibraryProvider
import org.trivaris.music.data.WavAudioEngine
import org.trivaris.music.domain.PlaybackController


@Composable
@Preview
fun App() {
    val audioEngine = remember { WavAudioEngine() }
    val libraryProvider = remember { MockLibraryProvider() }
    val playbackController = remember { PlaybackController(audioEngine) }

    MaterialTheme {
        MainScreen(
            controller = playbackController,
            libraryProvider = libraryProvider
        )
    }
}