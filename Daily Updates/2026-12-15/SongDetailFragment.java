package com.example.taskmanager;

import android.os.Bundle;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import android.os.Handler;
import java.util.concurrent.CompletableFuture;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

public class SongDetailFragment extends Fragment {
    private final ExecutorService executor = Executors.newFixedThreadPool(3);
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    
    public SongDetailFragment(){super(R.layout.fragment_song_detail);}
    private static final String ARG_TITLE = "title";
    private static final String ARG_ARTIST = "artist";
    private static final String ARG_DESC = "desc";

    // newInstance. Creates the fragment AND packs the song's data into it.
    public static SongDetailFragment newInstance(Song song) {
        SongDetailFragment fragment = new SongDetailFragment();   // 1. make an empty fragment

        Bundle args = new Bundle();                               // 2. make an empty box
        args.putString(ARG_TITLE, song.getTitle());               // 3. put the title in, under the key "title"
        args.putString(ARG_ARTIST, song.getArtist());             //    put the artist in, under "artist"
        args.putString(ARG_DESC, song.getDesc());

        fragment.setArguments(args);                              // 4. attach the box to the fragment
        return fragment;
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Safe Args: typed getters generated from nav_graph.xml, no string keys
//        SongDetailFragmentArgs args = SongDetailFragmentArgs.fromBundle(requireArguments());

        //get textViews from detail page UI
        TextView txtTitle = view.findViewById(R.id.txt_detail_title);
        TextView txtArtist = view.findViewById(R.id.txt_detail_artist);
        TextView textDesc = view.findViewById(R.id.txt_detail_desc);
        Button btnFav = view.findViewById(R.id.btn_favorite);

        Button btnLyrics = view.findViewById(R.id.btn_load_lyrics);
        TextView txtLyrics = view.findViewById(R.id.txt_lyrics);

        //Callbacks and callbacks hell
//        interface LyricsCallback {
//            void onSuccess(String lyrics);
//            void onError(Exception e);
//        }

//        void loadLyrics(String title, LyricsCallback callback) {
//            executor.execute(() -> {
//                try {
//                    Thread.sleep(3000);
//                    String lyrics = "La la la";
//                    mainHandler.post(() -> callback.onSuccess(lyrics));
//                } catch (InterruptedException e) {
//                    mainHandler.post(() -> callback.onError(e));
//                }
//            });
//        }

//        loadSong(id, song ->
//                loadLyrics(song.getTitle(), lyrics ->
//                        translate(lyrics, translated ->
//                                showResult(translated)))); //and so on .........


        btnLyrics.setOnClickListener(v -> {
            txtLyrics.setText("Loading...");

            CompletableFuture
                    .supplyAsync(() -> {                       // step 1: background, returns a result
                        try {
                            Thread.sleep(3000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        return "la la la, these are the lyrics";
                    }, executor)
                    .thenApply(lyrics -> lyrics.toUpperCase())     // step 2: transform it (still background)
                    .thenAccept(result -> mainHandler.post(() -> { // step 3: show it on the main thread
                        if (getView() != null) txtLyrics.setText(result);
                    }))
                    .exceptionally(error -> {                      // any step failed
                        mainHandler.post(() -> {
                            if (getView() != null) txtLyrics.setText("Could not load lyrics");
                        });
                        return null;
                    });
        });

        //executeService


//        btnLyrics.setOnClickListener(v -> {
//            txtLyrics.setText("Loading...");
//
//
//            executor.execute(()->{
//                Log.d("Lyrics", "Working on:" + Thread.currentThread().getName());
//                try {
//                    Thread.sleep(3000);
//                } catch (InterruptedException e){
//                    return ;
//                }
//                String lyrics = "La la la, these are the lyrics";
//                mainHandler.post(() -> {
//                    if (getView() != null) {                                   // is the screen still here?
//                        txtLyrics.setText(lyrics);
//                    }
//                });
//            });

            // background thread
//            new Thread(()->{
//                try {
//                    Thread.sleep(6000);              // pretend to load from a server (6 seconds)
//                } catch (InterruptedException e) {
//                    e.printStackTrace();
//                }
//                String lyrics = "La la la, these are the lyrics";
//                mainHandler.post(()->txtLyrics.setText(lyrics));
//            }).start();

//        });

        btnFav.setOnClickListener(v->
                Snackbar.make(view, "Added to favorites", Snackbar.LENGTH_LONG)
                        .setAnchorView(requireActivity().findViewById(R.id.bottom_nav))
                        .setAction("Undo", undo ->
                                Toast.makeText(requireContext(), "Removed", Toast.LENGTH_SHORT).show())
                        .show());

        //get Args values for those textViews

        SongDetailFragmentArgs args = SongDetailFragmentArgs.fromBundle(requireArguments());
        txtTitle.setText(args.getTitle());
        txtArtist.setText(args.getArtist());
        textDesc.setText(args.getDesc());


    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        executor.shutdownNow();     // stop the helpers, and interrupt any order in progress
    }
}
