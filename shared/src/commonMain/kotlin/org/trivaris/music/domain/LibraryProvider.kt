package org.trivaris.music.domain

interface LibraryProvider {
    fun fetchSongs(strategy: SortingStrategy): List<Song>
}