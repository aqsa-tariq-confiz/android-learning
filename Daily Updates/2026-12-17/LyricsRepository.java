package com.example.taskmanager;

public class LyricsRepository {
    // Slow: must be called from a background thread
    public String fetchLyrics(String title) {
        try {
            Thread.sleep(3000);          // pretend this is a network call
        } catch (InterruptedException e) {
            return null;
        }
        return "La la la, these are the lyrics of " + title;
    }
}
