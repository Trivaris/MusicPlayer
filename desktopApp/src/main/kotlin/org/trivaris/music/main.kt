package org.trivaris.music

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import org.trivaris.music.ui.App

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Music Player MVP",
    ) {
        App()
    }
}