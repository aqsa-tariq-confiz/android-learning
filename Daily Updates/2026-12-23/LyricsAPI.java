package com.example.taskmanager;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface LyricsAPI {
    @GET("v1/{artist}/{title}")
    Call<LyricsResponseDto> getLyrics(
            @Path("artist") String artist,
            @Path("title") String title
    );
}
