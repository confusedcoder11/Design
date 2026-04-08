package org.bhupendra.lld.musicStreamingService;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Getter
public class MusicLibrary {
    private static MusicLibrary instance;
    private Map<String,Album> albums;
    private Map<String,Song> songs;
    private Map<String,Artist> artists;

    private MusicLibrary() {
        albums=new ConcurrentHashMap<>();
        songs=new ConcurrentHashMap<>();
        artists=new ConcurrentHashMap<>();
    }
    public static MusicLibrary getInstance() {
        if (instance == null) {
            synchronized (MusicLibrary.class) {
                if (instance == null) {
                    instance = new MusicLibrary();
                }
            }
        }
        return instance;
    }

    public void addAlbum(Album album) {
        albums.put(album.getAlbumId(), album);
    }

    public void addSong(Song song) {
        songs.put(song.getSongId(),song);
    }
    public void addArtist(Artist artist) {
        artists.put(artist.getArtistId(),artist);
    }

    public List<Song> searchSongs(String query) {
        List<Song> songList=new ArrayList<>();
        for (Song song : songs.values()) {
            if(song.getTitle().toLowerCase().contains(query.toLowerCase())) {
                songList.add(song);
            }
        }
        return songList;
    }

}
