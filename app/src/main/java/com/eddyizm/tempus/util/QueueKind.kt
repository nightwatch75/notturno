package com.eddyizm.tempus.util

object QueueKind {
    /** True when every song of a queue of two or more belongs to the same album. */
    @JvmStatic
    fun isAlbumQueue(albumIds: List<String?>): Boolean =
        albumIds.size >= 2 && albumIds.first() != null && albumIds.all { it == albumIds.first() }

    enum class Mode { NONE, ALBUM, ARTIST, ALL }

    /**
     * What the queue is right now. A focused artist or a global shuffle is recognized by the playing song, so an
     * unrelated queue is never mistaken for one; both win over an album queue.
     */
    @JvmStatic
    fun modeOf(
        albumIds: List<String?>,
        songId: String?,
        globalShuffleIds: Set<String>,
        artistShuffleId: String?,
        artistId: String?
    ): Mode = when {
        artistShuffleId != null && artistShuffleId == artistId -> Mode.ARTIST
        songId != null && songId in globalShuffleIds -> Mode.ALL
        isAlbumQueue(albumIds) -> Mode.ALBUM
        else -> Mode.NONE
    }
}
