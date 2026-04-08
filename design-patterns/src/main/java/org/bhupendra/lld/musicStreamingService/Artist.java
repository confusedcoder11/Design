package org.bhupendra.lld.musicStreamingService;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;


@Getter
public class Artist {
    private String artistId;
    private String artistName;
    private List<Song> songs;
    private List<Album> albums;

    public Artist(String artistId, String artistName) {
        this.artistId = artistId;
        this.artistName = artistName;
        this.songs = new ArrayList<>();
        this.albums = new ArrayList<>();
    }

    public void addSong(Song song) {
        songs.add(song);
    }

    public void addSongs(List<Song> songs) {
        this.songs.addAll(songs);
    }

    public void addSongToAlbum(Album album,Song song) {
        albums.stream().filter(album1 -> album1.getAlbumId().equals(album.getAlbumId()))
                .findFirst().ifPresent(album1 -> album1.addSong(song));
    }

    public void addAlbum(Album album) {
        albums.add(album);
    }
}
