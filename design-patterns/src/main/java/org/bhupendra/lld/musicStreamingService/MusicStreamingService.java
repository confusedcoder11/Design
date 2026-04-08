package org.bhupendra.lld.musicStreamingService;

import java.util.ArrayList;
import java.util.List;

public class MusicStreamingService {
    private MusicLibrary musicLibrary;
    private MusicRecommender musicRecommender;
    private UserManager userManager;

    public MusicStreamingService(){
        musicLibrary=MusicLibrary.getInstance();
        musicRecommender=MusicRecommender.getInstance();
        userManager=UserManager.getInstance();
    }

    public List<Song> getRecommendedSongs(User user) {
        return musicRecommender.getRecommendedSongs(user);
    }

    public List<Song> searchSongs(String query) {
        return musicLibrary.searchSongs(query);
    }

    public List<Song> browseSongs() {
        return new ArrayList<>( musicLibrary.getSongs().values());
    }

    public User login(String username, String password) {
        return userManager.loginUser(username, password);
    }
}
