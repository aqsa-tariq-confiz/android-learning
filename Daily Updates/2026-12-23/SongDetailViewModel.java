package com.example.taskmanager;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;

public class SongDetailViewModel extends ViewModel {

    // MediatorLiveData: our own state, which can also listen to the repository's LiveData
    private final MediatorLiveData<SongDetailUiState> uiState = new MediatorLiveData<>();
    private final SavedStateHandle state;
    private final LyricsRepository repository;
    private LiveData<Result<String>> lyricsRequest;     // the request we are currently listening to

    public SongDetailViewModel(LyricsRepository repository, SavedStateHandle state) {
        Log.d("Lyrics", "ViewModel created");

        this.repository = repository;
        this.state = state;

        // Start from what was saved (survives process death), or empty
        uiState.setValue(new SongDetailUiState(
                state.get("artist"),
                state.get("title"),
                false,
                state.get("lyrics"),
                Boolean.TRUE.equals(state.get("favorite")),
                null));
    }

    // The fragment can READ and OBSERVE, but not change it
    public LiveData<SongDetailUiState> getUiState() {
        return uiState;
    }

    private SongDetailUiState current() {
        return uiState.getValue();
    }

    public void loadLyrics() {
        // Stop listening to an older request, if there was one
        if (lyricsRequest != null) {
            uiState.removeSource(lyricsRequest);
        }

        lyricsRequest = repository.getLyrics(current().getArtist(), current().getTitle());

        // Turn each Result from the repository into a new UiState
        uiState.addSource(lyricsRequest, result -> {
            if (result.status == Result.Status.LOADING) {
                uiState.setValue(current().withLoading(true));
            } else if (result.status == Result.Status.SUCCESS) {
                state.set("lyrics", result.data);                  // save the small piece for process death
                uiState.setValue(current().withLyrics(result.data));
            } else {
                uiState.setValue(current().withError(result.error));
            }
        });
    }

    public void toggleFavorite() {
        boolean fav = !current().isFavorite();
        state.set("favorite", fav);
        uiState.setValue(current().withFavorite(fav));
    }

    // Called when the screen is gone for good (not on rotation)
    @Override
    protected void onCleared() {
        Log.d("Lyrics", "ViewModel cleared");
    }
}
