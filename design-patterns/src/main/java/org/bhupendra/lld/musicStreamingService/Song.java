package org.bhupendra.lld.musicStreamingService;

import lombok.Getter;

@Getter
public class Song {
    private String songId;
    private String title;
    private Artist artist;
    private Album album;
    private int durationInSeconds;
    private String audioUrl;

    public Song(String songId, String title, Artist artist, Album album, int durationInSeconds, String audioUrl) {
        this.songId = songId;
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.durationInSeconds = durationInSeconds;
        this.audioUrl = audioUrl;
    }
}
