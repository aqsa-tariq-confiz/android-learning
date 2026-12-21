package com.example.taskmanager;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SongRepository {

    private final ITunesApi api;
    private final SongDao dao;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public SongRepository(ITunesApi api, SongDao dao) {
        this.api = api;
        this.dao = dao;
    }

    public LiveData<Result<List<Song>>> searchSongs(String term) {
        MediatorLiveData<Result<List<Song>>> result = new MediatorLiveData<>();
        result.setValue(Result.loading());

        // 1. The UI reads from the database: the single source of truth
        LiveData<List<SongEntity>> fromDb = dao.getSongs(term);
        result.addSource(fromDb, entities -> {
            if (entities != null && !entities.isEmpty()) {
                result.setValue(Result.success(entitiesToSongs(entities)));
            }
        });

        // 2. The network refreshes the database
        api.searchSongs(term, "song", 50).enqueue(new Callback<SearchResponseDto>() {
            @Override
            public void onResponse(@NonNull Call<SearchResponseDto> call, @NonNull Response<SearchResponseDto> response) {
                SearchResponseDto body = response.body();
                if (response.isSuccessful() && body != null && body.results != null) {
                    List<SongEntity> entities = dtosToEntities(body.results, term);
                    executor.execute(() -> {               // Room writes must be off the main thread
                        dao.deleteByTerm(term);
                        dao.insertAll(entities);           // → Room re-runs getSongs → UI updates by itself
                    });
                } else {
                    showErrorIfNothingSaved(result, fromDb, "Server error (" + response.code() + ")");
                }
            }

            @Override
            public void onFailure(@NonNull Call<SearchResponseDto> call, @NonNull Throwable t) {
                showErrorIfNothingSaved(result, fromDb, "No internet connection");
            }
        });

        return result;
    }

    private void showErrorIfNothingSaved(MediatorLiveData<Result<List<Song>>> result,
                                         LiveData<List<SongEntity>> fromDb, String message) {
        List<SongEntity> saved = fromDb.getValue();
        if (saved == null || saved.isEmpty()) {
            result.setValue(Result.error(message));        // nothing to show offline
        }                                                  // otherwise keep showing saved songs
    }

    private List<SongEntity> dtosToEntities(List<TrackDto> dtos, String term) {
        List<SongEntity> list = new ArrayList<>();
        for (TrackDto dto : dtos) {
            SongEntity e = new SongEntity();
            e.id = dto.trackId;
            e.title = dto.trackName;
            e.artist = dto.artistName;
            // Safe Args crashes on null text, so a missing album becomes ""
            e.album = dto.collectionName == null ? "" : dto.collectionName;
            e.searchTerm = term;
            list.add(e);
        }
        return list;
    }

    private List<Song> entitiesToSongs(List<SongEntity> entities) {
        List<Song> list = new ArrayList<>();
        for (SongEntity e : entities) {
            list.add(new Song(e.id, e.title, e.artist, e.album));
        }
        return list;
    }
}