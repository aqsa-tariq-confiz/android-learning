package com.example.taskmanager;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.util.concurrent.TimeUnit;

public class ApiClient {
    private static ITunesApi api;

    public static ITunesApi getApi() {
        if (api == null) {
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.BODY);        // log full requests and responses

            OkHttpClient client = new OkHttpClient.Builder()
                    .addInterceptor(logging)
                    .connectTimeout(10, TimeUnit.SECONDS)               // give up connecting after 10 s
                    .readTimeout(15, TimeUnit.SECONDS)                  // give up waiting for data after 15 s
                    .build();

            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl("https://itunes.apple.com/")               // must end with /
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create()) // JSON → DTOs
                    .build();

            api = retrofit.create(ITunesApi.class);                     // Retrofit writes the implementation
        }
        return api;
    }
}
