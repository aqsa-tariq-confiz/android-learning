package com.example.taskmanager;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SongDetailViewModel extends ViewModel {

    private final MutableLiveData<SongDetailUiState> uiState;
    private final SavedStateHandle state;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final LyricsRepository repository;

    public SongDetailViewModel(LyricsRepository repository, SavedStateHandle state) {
        Log.d("Lyrics", "ViewModel created");

        this.repository = repository;
        this.state = state;

        // Start from what was saved (survives process death), or empty
        uiState = new MutableLiveData<>(new SongDetailUiState(
                state.get("title"),
                false,
                state.get("lyrics"),
                Boolean.TRUE.equals(state.get("favorite"))));
    }

    // The fragment can READ and OBSERVE, but not change it
    public LiveData<SongDetailUiState> getUiState() {
        return uiState;
    }

    private SongDetailUiState current() {
        return uiState.getValue();
    }

    public void loadLyrics() {
        uiState.setValue(current().withLoading(true));
        String title = current().getTitle();
        executor.execute(() -> {
            String text = repository.fetchLyrics(title);
            if (text != null) {
                state.set("lyrics", text);                          // save the small piece for process death
                uiState.postValue(current().withLyrics(text));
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
        executor.shutdownNow();
    }
}
