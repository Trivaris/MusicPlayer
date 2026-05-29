package org.trivaris.music.data

import org.trivaris.music.domain.LibraryProvider
import org.trivaris.music.domain.Song
import org.trivaris.music.domain.SortingStrategy

class MockLibraryProvider: LibraryProvider {
    override fun fetchSongs(strategy: SortingStrategy): List<Song> {
        val songs = listOf(
            Song("Some Song #1", "/music/song1.wav"),
            Song("Some Song #2", "/music/song2.wav")
        )

        return when (strategy) {
            SortingStrategy.ALPHABETICAL -> songs.sortedBy { it.title }
            SortingStrategy.NATURAL_ORDER -> songs
        }
    }
}

