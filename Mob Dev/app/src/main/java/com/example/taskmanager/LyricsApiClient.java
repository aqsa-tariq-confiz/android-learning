package com.example.taskmanager;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class LyricsApiClient {
    private static LyricsAPI api;

    public static LyricsAPI getApi() {
        if (api == null) {
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.BODY);        // log full requests and responses

            OkHttpClient client = new OkHttpClient.Builder()
                    .addInterceptor(logging)
                    .connectTimeout(10, TimeUnit.SECONDS)               // give up connecting after 10 s
                    .readTimeout(15, TimeUnit.SECONDS)                  // give up waiting for data after 15 s
                    .build();

            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl("https://api.lyrics.ovh/")               // must end with /
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create()) // JSON → DTOs
                    .build();

            api = retrofit.create(LyricsAPI.class);                     // Retrofit writes the implementation
        }
        return api;
    }
}
