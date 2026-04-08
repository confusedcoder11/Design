package org.bhupendra.lld.musicStreamingService;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Playlist {
    @Getter
    private String playlistId;
    @Getter
    private String name;
    @Getter
    private User createdBy;
    private Date createdOn;
    private List<Song> songs;

    public Playlist(String playlistId, String name, User createdBy) {
        this.playlistId = playlistId;
        this.name = name;
        this.createdBy = createdBy;
        this.createdOn = new Date();
        this.songs = new ArrayList<>();
    }

    public void addSong(Song song) {
        this.songs.add(song);
    }

    public void deleteSong(Song song) {
        this.songs.remove(song);
    }


}
