package com.example.taskmanager;

public class SongDetailUiState {

    private final String title;
    private final String artist;
    private final boolean loading;
    private final String lyrics;        // null = not loaded yet
    private final boolean favorite;
    private final String error;         // null = no error

    public SongDetailUiState(String artist, String title, boolean loading, String lyrics, boolean favorite, String error) {
        this.title = title;
        this.artist = artist;
        this.loading = loading;
        this.lyrics = lyrics;
        this.favorite = favorite;
        this.error = error;
    }

    public String getTitle() { return title; }

    public String getArtist() {return  artist;}
    public boolean isLoading() { return loading; }
    public String getLyrics() { return lyrics; }
    public boolean isFavorite() { return favorite; }
    public String getError() { return error; }

    // Derived value: calculated from the state, like a selector
    public String getSummary() {
        String words = (lyrics == null) ? "No lyrics" : lyrics.split(" ").length + " words";
        return favorite ? words + " · ★ Favorite" : words;
    }

    // "Copy with one change": Java's version of { ...state, loading: true }
    public SongDetailUiState withLoading(boolean loading) {
        return new SongDetailUiState(artist, title, loading, lyrics, favorite, null);    // a new load clears the old error
    }

    public SongDetailUiState withLyrics(String lyrics) {
        return new SongDetailUiState(artist, title, false, lyrics, favorite, null);      // done loading
    }

    public SongDetailUiState withError(String error) {
        return new SongDetailUiState(artist, title, false, lyrics, favorite, error);     // done loading, keep old lyrics
    }

    public SongDetailUiState withFavorite(boolean favorite) {
        return new SongDetailUiState(artist, title, loading, lyrics, favorite, error);
    }
}
