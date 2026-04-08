package org.bhupendra.lld.musicStreamingService;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class MusicRecommender {
    private static MusicRecommender instance;

    private MusicRecommender() {}

    public static synchronized MusicRecommender getInstance() {
        if (instance == null) {
            instance = new MusicRecommender();
        }
        return instance;
    }

    public List<Song> getRecommendedSongs(User user) {
        List<Song> recommendedSongs = new ArrayList<>();
        Set<Song> likedSongs=user.getLikedSongs();

        if(likedSongs==null || likedSongs.isEmpty()){
            return recommendedSongs;
        }

        // Very simple recommendation: similar songs by same artist
        Song song=likedSongs.stream().findFirst().get();

        recommendedSongs.addAll(song.getArtist().getSongs());

        return recommendedSongs;
    }
}
