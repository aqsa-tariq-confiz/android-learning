package com.example.taskmanager;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SongDetailViewModel extends ViewModel {

    private final MutableLiveData<String> lyrics = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isFavorite = new MutableLiveData<>(false);
    private final MediatorLiveData<String> summary = new MediatorLiveData<>();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public SongDetailViewModel() {
        Log.d("Lyrics", "ViewModel created");

        // summary listens to both: when either one changes, rebuild the text
        summary.addSource(lyrics, text -> summary.setValue(buildSummary(text, isFavorite.getValue())));
        summary.addSource(isFavorite, fav -> summary.setValue(buildSummary(lyrics.getValue(), fav)));
    }

    // The fragment can READ and OBSERVE, but not change it
    public LiveData<String> getLyrics() {
        return lyrics;
    }

    public LiveData<String> getSummary() {
        return summary;
    }

    // The fragment asks; the ViewModel does the work
    public void loadLyrics() {
        lyrics.setValue("Loading...");
        executor.execute(() -> {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                return;
            }
            lyrics.postValue("La la la, these are the lyrics");
        });
    }

    public void toggleFavorite() {
        Boolean current = isFavorite.getValue();
        isFavorite.setValue(current == null || !current);
    }

    private String buildSummary(String text, Boolean favorite) {
        String words = (text == null) ? "No lyrics" : text.split(" ").length + " words";
        String fav = (favorite != null && favorite) ? " · ★ Favorite" : "";
        return words + fav;
    }

    // Called when the screen is gone for good (not on rotation)
    @Override
    protected void onCleared() {
        Log.d("Lyrics", "ViewModel cleared");
        executor.shutdownNow();
    }
}
