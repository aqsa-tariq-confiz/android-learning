package com.example.taskmanager;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

public class SongListViewModelFactory implements ViewModelProvider.Factory {

    private final SongRepository repository;

    public SongListViewModelFactory(SongRepository repository) {
        this.repository = repository;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        return (T) new SongListViewModel(repository);
    }
}
