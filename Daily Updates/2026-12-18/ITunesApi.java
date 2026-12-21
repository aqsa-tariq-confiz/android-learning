package com.example.taskmanager;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ITunesApi {
    @GET("search")
    Call<SearchResponseDto> searchSongs(
            @Query("term") String term,
            @Query("entity") String entity,
            @Query("limit") int limit
    );
}
