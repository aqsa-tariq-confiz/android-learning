package com.example.taskmanager;

public class SongDetailUiState {

    private final String title;
    private final boolean loading;
    private final String lyrics;        // null = not loaded yet
    private final boolean favorite;

    public SongDetailUiState(String title, boolean loading, String lyrics, boolean favorite) {
        this.title = title;
        this.loading = loading;
        this.lyrics = lyrics;
        this.favorite = favorite;
    }

    public String getTitle() { return title; }
    public boolean isLoading() { return loading; }
    public String getLyrics() { return lyrics; }
    public boolean isFavorite() { return favorite; }

    // Derived value: calculated from the state, like a selector
    public String getSummary() {
        String words = (lyrics == null) ? "No lyrics" : lyrics.split(" ").length + " words";
        return favorite ? words + " · ★ Favorite" : words;
    }

    // "Copy with one change": Java's version of { ...state, loading: true }
    public SongDetailUiState withLoading(boolean loading) {
        return new SongDetailUiState(title, loading, lyrics, favorite);
    }

    public SongDetailUiState withLyrics(String lyrics) {
        return new SongDetailUiState(title, false, lyrics, favorite);   // done loading
    }

    public SongDetailUiState withFavorite(boolean favorite) {
        return new SongDetailUiState(title, loading, lyrics, favorite);
    }
}