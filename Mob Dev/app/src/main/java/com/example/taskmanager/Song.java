package com.example.taskmanager;

public class Song {
    private final String title;
    private final String artist;
    private final long id;
    private final String desc;

    public Song(long id, String title, String artist, String desc){
        this.title = title;
        this.artist = artist;
        this.id = id;
        this.desc = desc;
    }

    public String getTitle(){
        return title;
    }

    public String getArtist(){
        return artist;
    }
    public long getId() {return  id;}
    public String getDesc(){ return desc;}

}
