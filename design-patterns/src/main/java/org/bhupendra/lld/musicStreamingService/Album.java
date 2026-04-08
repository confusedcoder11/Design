package org.bhupendra.lld.musicStreamingService;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Getter
public class Album {
    private String albumId;
    private String title;
    private Artist artist;
    private List<Song> songs;
    private Date releaseDate;
    private String coverArtUrl;

    public Album(String albumId, String title, Artist artist,List<Song>songs, Date releaseDate, String coverArtUrl) {
        this.albumId = albumId;
        this.title = title;
        this.artist = artist;
        this.songs = songs;
        this.releaseDate = releaseDate;
        this.coverArtUrl = coverArtUrl;
    }

    public void addSong(Song song) {
        songs.add(song);
    }

    public void addSongs(List<Song> songs) {
        this.songs.addAll(songs);
    }

}
