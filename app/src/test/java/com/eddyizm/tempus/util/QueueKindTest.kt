package com.eddyizm.tempus.util

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QueueKindTest {
    @Test fun queueOfOneAlbumIsAnAlbumQueue() = assertTrue(QueueKind.isAlbumQueue(listOf("a1", "a1", "a1")))
    @Test fun mixedAlbumsAreNotAnAlbumQueue() = assertFalse(QueueKind.isAlbumQueue(listOf("a1", "a2", "a1")))
    @Test fun singleSongIsNotAnAlbumQueue() = assertFalse(QueueKind.isAlbumQueue(listOf("a1")))
    @Test fun songsWithoutAlbumAreNotAnAlbumQueue() = assertFalse(QueueKind.isAlbumQueue(listOf(null, null)))
    @Test fun emptyQueueIsNotAnAlbumQueue() = assertFalse(QueueKind.isAlbumQueue(emptyList()))

    private fun mode(
        albums: List<String?> = listOf("a1", "a2", "a3"),
        songId: String? = "s1",
        globalIds: Set<String> = emptySet(),
        artistShuffleId: String? = null,
        artistId: String? = "r1"
    ) = QueueKind.modeOf(albums, songId, globalIds, artistShuffleId, artistId)

    @Test fun plainQueueHasNoMode() = org.junit.Assert.assertEquals(QueueKind.Mode.NONE, mode())
    @Test fun albumQueueIsAlbumMode() =
        org.junit.Assert.assertEquals(QueueKind.Mode.ALBUM, mode(albums = listOf("a1", "a1")))
    @Test fun songFromGlobalShuffleIsAllMode() =
        org.junit.Assert.assertEquals(QueueKind.Mode.ALL, mode(globalIds = setOf("s1", "s2")))
    @Test fun songOutsideGlobalShuffleIsNotAllMode() =
        org.junit.Assert.assertEquals(QueueKind.Mode.NONE, mode(globalIds = setOf("s9")))
    @Test fun focusedArtistIsArtistMode() =
        org.junit.Assert.assertEquals(QueueKind.Mode.ARTIST, mode(artistShuffleId = "r1"))
    @Test fun otherArtistIsNotArtistMode() =
        org.junit.Assert.assertEquals(QueueKind.Mode.NONE, mode(artistShuffleId = "r2"))
    @Test fun artistModeWinsOverAlbumQueue() =
        org.junit.Assert.assertEquals(QueueKind.Mode.ARTIST, mode(albums = listOf("a1", "a1"), artistShuffleId = "r1"))
    @Test fun allModeWinsOverAlbumQueue() =
        org.junit.Assert.assertEquals(QueueKind.Mode.ALL, mode(albums = listOf("a1", "a1"), globalIds = setOf("s1")))
}
