package org.trivaris.music.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.trivaris.music.domain.LibraryProvider
import org.trivaris.music.domain.PlaybackController
import org.trivaris.music.domain.PlaybackState
import org.trivaris.music.domain.Song
import org.trivaris.music.domain.SortingStrategy

@Composable
fun MainScreen(
    controller: PlaybackController,
    libraryProvider: LibraryProvider
) {
    val playbackState by controller.playbackState.collectAsState()

    val songs = remember { libraryProvider.fetchSongs(SortingStrategy.NATURAL_ORDER) }

    Scaffold(
        bottomBar = {
            PlaybackBar(
                playbackState = playbackState,
                onPause = controller::pause,
                onResume = controller::resume
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            items(songs) { song ->
                val isCurrentSong = when (playbackState) {
                    is PlaybackState.Playing -> (playbackState as PlaybackState.Playing).song == song
                    is PlaybackState.Paused -> (playbackState as PlaybackState.Paused).song == song
                    PlaybackState.Idle -> false
                }

                SongRow(
                    song = song,
                    isCurrentSong = isCurrentSong,
                    onClick = { controller.play(song) }
                )
            }
        }
    }
}

@Composable
private fun SongRow(
    song: Song,
    isCurrentSong: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (isCurrentSong) Color.LightGray.copy(alpha = 0.3f) else Color.Transparent

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .background(backgroundColor)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = song.title,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (isCurrentSong) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
private fun PlaybackBar(
    playbackState: PlaybackState,
    onPause: () -> Unit,
    onResume: () -> Unit
) {
    // Extract the song if we are playing or paused
    val currentSong = when (playbackState) {
        is PlaybackState.Playing -> playbackState.song
        is PlaybackState.Paused -> playbackState.song
        PlaybackState.Idle -> null
    }

    Surface(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = currentSong?.title ?: "No song playing",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold
            )

            if (currentSong != null) {
                val isPlaying = playbackState is PlaybackState.Playing

                IconButton(onClick = { if (isPlaying) onPause() else onResume() }) {
                    Text(
                        text = if (isPlaying) "||" else "▶",
                        style = MaterialTheme.typography.headlineMedium
                    )
                }
            }
        }
    }
}