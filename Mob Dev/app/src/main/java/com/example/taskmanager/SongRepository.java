package com.example.taskmanager;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SongRepository {

    private final ITunesApi api;

    public SongRepository(ITunesApi api) {
        this.api = api;
    }

    public LiveData<Result<List<Song>>> searchSongs(String term) {
        MutableLiveData<Result<List<Song>>> result = new MutableLiveData<>(Result.loading());

        api.searchSongs(term, "song", 50).enqueue(new Callback<SearchResponseDto>() {
            @Override
            public void onResponse(@NonNull Call<SearchResponseDto> call, @NonNull Response<SearchResponseDto> response) {
                SearchResponseDto body = response.body();
                if (response.isSuccessful() && body != null && body.results != null) {
                    List<Song> songs = new ArrayList<>();
                    for (TrackDto dto : body.results) {
                        songs.add(toDomain(dto));
                    }
                    result.setValue(Result.success(songs));
                } else {
                    result.setValue(Result.error("Server error (" + response.code() + ")"));
                }
            }

            @Override
            public void onFailure(@NonNull Call<SearchResponseDto> call, @NonNull Throwable t) {
                result.setValue(Result.error("No internet connection"));
            }
        });

        return result;
    }

    // DTO (the API's shape) → domain model (your app's shape)
    private Song toDomain(TrackDto dto) {
        // Safe Args crashes on null text, so a missing album becomes ""
        String album = dto.collectionName == null ? "" : dto.collectionName;
        return new Song(dto.trackId, dto.trackName, dto.artistName, album);
    }
}
