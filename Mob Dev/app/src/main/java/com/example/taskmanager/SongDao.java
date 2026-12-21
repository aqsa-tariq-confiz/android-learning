package com.example.taskmanager;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface SongDao {

    @Query("SELECT * FROM songs WHERE searchTerm = :term")
    LiveData<List<SongEntity>> getSongs(String term);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<SongEntity> songs);

    @Query("DELETE FROM songs WHERE searchTerm = :term")
    void deleteByTerm(String term);
}
