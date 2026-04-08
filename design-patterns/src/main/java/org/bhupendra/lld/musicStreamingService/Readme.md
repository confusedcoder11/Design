### 1. Requirements - Music Streaming Service

- The music streaming service should allow users to browse and search for songs, albums, and artists.
- Users should be able to create and manage playlists.
- The system should support user authentication and authorization.
- Users should be able to play, pause, skip, and seek within songs.
- The system should recommend songs and playlists based on user preferences and listening history.
- The system should handle concurrent requests and ensure smooth streaming experience for multiple users.
- The system should be scalable and handle a large volume of songs and users.
- The system should be extensible to support additional features such as social sharing and offline playback.

---

### 2.  🎵 Classes, Interfaces, and Enumerations for Online Music Streaming Service

| Class/Component           | Description                                                                                                                                                                                                                                                                                                                           |
|---------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **User**                  | The `User` class represents a registered user of the music streaming service.<br><br>**Properties:**<br>- User ID<br>- Username<br>- Password hash<br>- Email<br>- Playlists created by the user<br>- Listening history<br>- List of liked songs<br><br>**Methods:**<br>- Create playlists<br>- Delete playlists                      |
| **Playlist**              | The `Playlist` class represents a custom collection of songs created by a user.<br><br>**Properties:**<br>- Playlist ID<br>- Name<br>- User who created it<br>- List of songs<br>- Creation timestamp<br><br>**Methods:**<br>- Add songs<br>- Remove songs                                                                            |
| **Song**                  | The `Song` class represents an individual song available in the service.<br><br>**Properties:**<br>- Song ID<br>- Title<br>- Associated artist<br>- Associated album<br>- Duration (in seconds)<br>- URL of the audio file                                                                                                            |
| **Album**                 | The `Album` class represents a collection of songs released together.<br><br>**Properties:**<br>- Album ID<br>- Name<br>- Associated artist<br>- List of songs in the album<br>- Release date<br>- Cover art URL                                                                                                                      |
| **Artist**                | The `Artist` class represents a musical artist or band.<br><br>**Properties:**<br>- Artist ID<br>- Name<br>- List of albums they have released<br>- List of songs they have performed                                                                                                                                                 |
| **MusicLibrary**          | The `MusicLibrary` class is the central repository of all available songs, albums, and artists in the system.<br><br>**Design Pattern:** Singleton (single globally accessible instance).<br><br>**Methods:**<br>- Add new songs<br>- Add new albums<br>- Add new artists<br>- Search by keyword                                      |
| **UserManager**           | The `UserManager` class is responsible for handling user registration, login, and authentication.<br><br>**Design Pattern:** Singleton.<br><br>**Methods:**<br>- Register new user<br>- Authenticate existing user<br>- Manage user data                                                                                              |
| **MusicPlayer**           | The `MusicPlayer` class represents the music playback functionality for a user.<br><br>**Properties:**<br>- Playback queue<br>- Current playing song<br><br>**Methods:**<br>- Play song<br>- Pause song<br>- Resume song<br>- Skip song<br>- Seek within a song                                                                       |
| **MusicRecommender**      | The `MusicRecommender` class is responsible for generating music recommendations for users based on their listening history, liked songs, and general trends.<br><br>**Design Pattern:** Singleton.                                                                                                                                   |
| **MusicStreamingService** | The `MusicStreamingService` class serves as the entry point and main orchestrator of the music streaming system.<br><br>**Responsibilities:**<br>- Connects user management, music library, playback, and recommendation components.<br>- Handles user actions such as browsing, searching, listening, and receiving recommendations. |

---

### 3.  🧠 Visualizing the Flow (Simple View)

```
User → UserManager → (Login)
User → MusicLibrary → (Search Song)
User → MusicPlayer → (Play Song)
User → Playlist → (Add Song to Playlist)
User → MusicRecommender → (Get Recommendations)

```
---

### 4. ⚙️ How it fulfills Requirements

| Requirement                   | How it's handled |
|--------------------------------|------------------|
| **Browse & Search Songs**      | `MusicLibrary.searchSongs()`, `MusicStreamingService.searchSongs()` |
| **Create Playlists**           | `User.createPlaylist()`, `Playlist` class |
| **User Authentication**        | `UserManager.register()`, `UserManager.login()` |
| **Play/Pause/Skip/Seek**        | `MusicPlayer.play()`, `pause()`, `skip()`, `seek()` |
| **Recommendations**            | `MusicRecommender.recommendSongs(user)` |
| **Handle concurrent requests** | Singleton classes are thread-safe (synchronized) |
| **Scalability**                | Modular classes, stateless services.<br>In real system: distributed storage, load balancers. |
| **Extensibility**              | Easy to add offline mode, social sharing by extending `User`, `Playlist`, etc. |

---

# 📊 Relationships (Associations)

| Class/Component 1    | Relationship Type | Class/Component 2 |
|----------------------|-------------------|-------------------|
| **User**             | 1 → *             | **Playlist**      |
| **Playlist**         | * → 1             | **Song**          |
| **Song**             | 1 → 1             | **Artist**        |
| **Song**             | 1 → 1             | **Album**         |
| **Album**            | * → 1             | **Song**          |
| **Album**            | 1 → 1             | **Artist**        |
| **MusicLibrary**     | manages →         | **Song**, **Album**, **Artist** |
| **MusicPlayer**      | works with →      | **Song**, **User** |
| **MusicStreamingService** | coordinates all interactions with managers and users | - |

---

### 5. UML Diagram

```
+-----------------------------------+
|              Song                 |
+-----------------------------------+
| - id: String                      |
| - title: String                   |
| - artist: Artist                  |
| - album: Album                    |
| - durationInSeconds: int          |
| - audioUrl: String                |
+-----------------------------------+
| + getters/setters                 |
+-----------------------------------+

+-----------------------------------+
|              Album                |
+-----------------------------------+
| - id: String                      |
| - name: String                    |
| - artist: Artist                  |
| - songs: List<Song>               |
| - releaseDate: Date               |
| - coverArtUrl: String             |
+-----------------------------------+
| + getters/setters                 |
+-----------------------------------+

+-----------------------------------+
|              Artist               |
+-----------------------------------+
| - id: String                      |
| - name: String                    |
| - albums: List<Album>             |
| - songs: List<Song>               |
+-----------------------------------+
| + getters/setters                 |
+-----------------------------------+

+-----------------------------------+
|              Playlist             |
+-----------------------------------+
| - id: String                      |
| - name: String                    |
| - createdBy: User                 |
| - songs: List<Song>               |
| - createdAt: Date                 |
+-----------------------------------+
| + addSong(song: Song)              |
| + removeSong(song: Song)           |
| + getters/setters                 |
+-----------------------------------+

+-----------------------------------+
|              User                 |
+-----------------------------------+
| - id: String                      |
| - username: String                |
| - passwordHash: String            |
| - email: String                   |
| - playlists: List<Playlist>       |
| - listeningHistory: List<Song>    |
| - likedSongs: Set<String>         |
+-----------------------------------+
| + createPlaylist(name: String)    |
| + deletePlaylist(id: String)      |
| + getters/setters                 |
+-----------------------------------+

+-----------------------------------+
|           MusicLibrary (Singleton) |
+-----------------------------------+
| - songs: Map<String, Song>         |
| - albums: Map<String, Album>       |
| - artists: Map<String, Artist>     |
+-----------------------------------+
| + getInstance()                   |
| + addSong(song: Song)              |
| + searchSongs(query: String)       |
| + searchAlbums(query: String)      |
| + searchArtists(query: String)     |
+-----------------------------------+

+-----------------------------------+
|           UserManager (Singleton) |
+-----------------------------------+
| - users: Map<String, User>         |
+-----------------------------------+
| + getInstance()                   |
| + register(username, password, email) |
| + login(username, password)        |
+-----------------------------------+

+-----------------------------------+
|            MusicPlayer            |
+-----------------------------------+
| - user: User                      |
| - playbackQueue: Queue<Song>       |
| - currentSong: Song               |
| - currentSongPosition: int        |
+-----------------------------------+
| + play(song: Song)                |
| + pause()                         |
| + resume()                        |
| + skip()                          |
| + seek(seconds: int)              |
+-----------------------------------+

+-----------------------------------+
|        MusicRecommender (Singleton) |
+-----------------------------------+
| + getInstance()                   |
| + recommendSongs(user: User): List<Song> |
+-----------------------------------+

+-----------------------------------+
|        MusicStreamingService      |
+-----------------------------------+
| - musicLibrary: MusicLibrary       |
| - userManager: UserManager         |
| - musicRecommender: MusicRecommender |
+-----------------------------------+
| + browseSongs(): List<Song>        |
| + searchSongs(query: String): List<Song> |
| + login(username, password): User  |
| + getRecommendations(user: User): List<Song> |
+-----------------------------------+

```