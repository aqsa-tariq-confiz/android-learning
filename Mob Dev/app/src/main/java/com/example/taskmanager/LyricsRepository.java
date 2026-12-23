package com.example.taskmanager;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LyricsRepository {
    private final LyricsAPI api;


    public LyricsRepository(LyricsAPI api) {
        this.api = api;
    }

    public LiveData<Result<String>> getLyrics(String artist, String title) {
        MutableLiveData<Result<String>> result = new MutableLiveData<>(Result.loading()); //loading by default


        // The answer goes straight from the API to the screen (no database)

        api.getLyrics(artist, title).enqueue(new Callback<LyricsResponseDto>() {
            @Override
            public void onResponse(@NonNull Call<LyricsResponseDto> call, @NonNull Response<LyricsResponseDto> response) {
                LyricsResponseDto body = response.body();
                if (response.isSuccessful() && body != null && body.lyrics != null && !body.lyrics.trim().isEmpty()) {
                    result.setValue(Result.success(body.lyrics));
                } else if (response.code()==404) {
                    result.setValue(Result.error("No lyrics found for this song"));
                } else {
                    result.setValue(Result.error("Server error (" + response.code() + ")"));
                }
            }

            @Override
            public void onFailure(@NonNull Call<LyricsResponseDto> call, @NonNull Throwable t) {
                result.setValue(Result.error("No internet connection"));
            }
        });

        return result;
    }


}
