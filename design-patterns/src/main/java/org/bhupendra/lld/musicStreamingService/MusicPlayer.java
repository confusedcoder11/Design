package org.bhupendra.lld.musicStreamingService;

import java.util.*;


public class MusicPlayer {
    private Queue<Song> playbackQueue;
    private Song currentSong;
    private boolean playing;

    public MusicPlayer() {
        this.playbackQueue = new LinkedList<>();
        this.currentSong = null;
        this.playing = false;
    }

    public void addToPlaybackQueue(Song song) {
        playbackQueue.offer(song);
    }

    public void play(Song song) {
        // Play a new song immediately (clearing queue if needed)
        playbackQueue.clear();
        currentSong = song;
        playing = true;
        System.out.printf("Playing: %s%n", song.getTitle());
    }

    public void pause() {
        if (playing) {
            playing = false;
            System.out.println("Playback paused.");
        }
    }

    public void resume() {
        if(!playing && currentSong != null) {
            playing = true;
            System.out.printf("Resuming: %s%n", currentSong.getTitle());
        }

    }

    public void skip(){
         if (!playbackQueue.isEmpty()) {
             currentSong = playbackQueue.poll();
             playing=true;
             System.out.printf("Skipped! Now playing: %s%n", currentSong.getTitle());
         }else {
            currentSong = null;
            playing = false;
            System.out.println("No more songs in the queue.");
        }
    }

    public void seek(int seconds) {
        if (currentSong != null) {
            System.out.println("Seeking to " + seconds + " seconds in " + currentSong.getTitle());
        } else {
            System.out.println("No song is playing currently.");
        }
    }

    public void likeSong(Song song,User user) {
        user.addLikedSong(song);
    }

    public void shufflePlay() {
        if (playbackQueue.isEmpty()) {
            System.out.println("Playback queue is empty. Cannot shuffle play.");
            return;
        }
        List<Song> songs = new ArrayList<>(playbackQueue);
        Collections.shuffle(songs);
        currentSong = songs.get(0);
        playing = true;
        System.out.println("Shuffle Playing: " + currentSong.getTitle());
    }

    public void showQueue() {
        System.out.println("Current Playback Queue:");
        for (Song song : playbackQueue) {
            System.out.println("- " + song.getTitle());
        }
    }
}
