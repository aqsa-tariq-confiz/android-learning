package com.example.taskmanager;

import androidx.annotation.NonNull;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;

public class SongDetailViewModelFactory implements ViewModelProvider.Factory {

    private final LyricsRepository repository;

    public SongDetailViewModelFactory(LyricsRepository repository) {
        this.repository = repository;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass, @NonNull CreationExtras extras) {
        SavedStateHandle state = SavedStateHandleSupport.createSavedStateHandle(extras);
        return (T) new SongDetailViewModel(repository, state);
    }
}
