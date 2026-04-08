package org.bhupendra.lld.musicStreamingService;

import java.util.*;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initialize the service
        MusicStreamingService service = new MusicStreamingService();
        MusicPlayer player = new MusicPlayer();

        // Create dummy data
        Artist artist = new Artist(UUID.randomUUID().toString(), "Imagine Dragons");
        Album album = new Album(UUID.randomUUID().toString(), "Evolve", artist, new ArrayList<>(), new Date(), "coverUrl");

        Song song1 = new Song(UUID.randomUUID().toString(), "Believer", artist, album, 204, "url1");
        Song song2 = new Song(UUID.randomUUID().toString(), "Thunder", artist, album, 187, "url2");
        Song song3 = new Song(UUID.randomUUID().toString(), "Whatever It Takes", artist, album, 205, "url3");

        artist.addSongs(Arrays.asList(song1, song2, song3));
        album.addSongs(Arrays.asList(song1, song2, song3));

        MusicLibrary library = MusicLibrary.getInstance();
        library.addSong(song1);
        library.addSong(song2);
        library.addSong(song3);

        // User registration and login
        UserManager userManager = UserManager.getInstance();
        User user = userManager.registerUser("john_doe", "password123", "john@example.com");

        System.out.println("\n--- Login ---");
        User loggedInUser = service.login("john_doe", "password123");
        System.out.println("Logged in as: " + loggedInUser.getUsername());

        // Searching songs
        System.out.println("\n--- Search Songs ---");
        System.out.print("Enter search query: ");
        String query = scanner.nextLine();
        List<Song> foundSongs = service.searchSongs(query);

        if (foundSongs.isEmpty()) {
            System.out.println("No songs found!");
        } else {
            for (int i = 0; i < foundSongs.size(); i++) {
                System.out.println((i + 1) + ". " + foundSongs.get(i).getTitle());
            }
        }

        // Adding found songs to queue
        System.out.println("\nAdding songs to playback queue...");
        for (Song song : foundSongs) {
            player.addToPlaybackQueue(song);
        }

        // Show queue
        player.showQueue();

        // Play first song
        if (!foundSongs.isEmpty()) {
            Song firstSong = foundSongs.get(0);
            System.out.println("\nPlaying the first song...");
            player.play(firstSong);

            // Add to listening history
            player.likeSong(firstSong, user);
            loggedInUser.addListeningSong(firstSong);
        }

        // Create Playlist
        System.out.println("\n--- Create Playlist ---");
        Playlist playlist = loggedInUser.createPlaylist("My Favorites");
        if (!foundSongs.isEmpty()) {
            playlist.addSong(foundSongs.get(0));
        }
        System.out.println("Playlist created: " + playlist.getName());

        // Recommendations
        System.out.println("\n--- Recommendations ---");
        List<Song> recommendations = service.getRecommendedSongs(loggedInUser);
        if (recommendations.isEmpty()) {
            System.out.println("No recommendations yet.");
        } else {
            for (Song s : recommendations) {
                System.out.println("- " + s.getTitle());
            }
        }

        // Simulate player controls
        System.out.println("\n--- Player Controls ---");
        player.pause();
        player.resume();
        player.seek(60);
        player.skip(); // Play next song from queue
        player.skip(); // Play next song
        player.skip(); // Should say queue is empty

        scanner.close();
    }
}


