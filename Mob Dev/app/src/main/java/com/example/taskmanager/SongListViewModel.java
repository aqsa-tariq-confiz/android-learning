package com.example.taskmanager;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;

import java.util.List;

public class SongListViewModel extends ViewModel {

    private final MutableLiveData<String> query = new MutableLiveData<>("cold play");
    private final LiveData<Result<List<Song>>> songs;

    public SongListViewModel(SongRepository repository) {
        songs = Transformations.switchMap(query, repository::searchSongs); //term -> repository.searchSongs(term).
    }

    public LiveData<Result<List<Song>>> getSongs() {
        return songs;
    }

    public void search(String term) {
        query.setValue(term);
    }
}
