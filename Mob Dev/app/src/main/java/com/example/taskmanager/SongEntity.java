package com.example.taskmanager;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "songs")
public class SongEntity {

    @PrimaryKey
    public long id;

    public String title;
    public String artist;
    public String album;
    public String searchTerm;     // which search this song came from
}
