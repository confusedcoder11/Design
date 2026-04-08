package org.bhupendra.lld.musicStreamingService;

import lombok.Getter;

import java.util.*;

@Getter
public class User {
    private String id;
    private String username;
    private String email;
    private String passwordHash;
    @Getter
    private List<Playlist> playlists;
    @Getter
    private List<Song> listeningHistory;
    @Getter
    private Set<Song> likedSongs;

    public User(String id, String username, String email, String passwordHash) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.playlists = new ArrayList<>();
        listeningHistory = new ArrayList<>();
        this.likedSongs = new HashSet<>();
    }

    public void addListeningSong(Song song) {
        this.listeningHistory.add(song);
    }

    public void addLikedSong(Song song) {
        this.likedSongs.add(song);
    }

    public void deletePlaylist(String playlistId) {
        playlists.removeIf(playlist -> playlist.getPlaylistId().equals(playlistId));
    }

    public Playlist createPlaylist(String name) {
        Playlist playlist=new Playlist(UUID.randomUUID().toString()+id,name,this);
        playlists.add(playlist);
        return playlist;
    }
}
