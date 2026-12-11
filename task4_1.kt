fun main() {
    val defaultPlaylist = listOf(
        "Song A",
        "Song B",
        "Song C",
        "Song D",
        "Song E"
    )

    val likedSongs = mutableListOf<String>()

    likedSongs.add("Song A")
    likedSongs.add("Song C")
    likedSongs.add("Song F")

    println("Default playlist: $defaultPlaylist")
    println("Liked songs: $likedSongs")
}