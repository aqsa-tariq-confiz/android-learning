package com.example.taskmanager;

import android.os.Bundle;
import android.util.Log;

import androidx.lifecycle.LiveData;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

public class SongDetailFragment extends Fragment {
    private SongDetailViewModel viewModel;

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


        viewModel = new ViewModelProvider(this, new SongDetailViewModelFactory(new LyricsRepository()))
                .get(SongDetailViewModel.class);


        // Safe Args: typed getters generated from nav_graph.xml, no string keys
//        SongDetailFragmentArgs args = SongDetailFragmentArgs.fromBundle(requireArguments());

        //get textViews from detail page UI
        TextView txtTitle = view.findViewById(R.id.txt_detail_title);
        TextView txtArtist = view.findViewById(R.id.txt_detail_artist);
        TextView textDesc = view.findViewById(R.id.txt_detail_desc);
        Button btnFav = view.findViewById(R.id.btn_favorite);

        Button btnLyrics = view.findViewById(R.id.btn_load_lyrics);
        TextView txtLyrics = view.findViewById(R.id.txt_lyrics);
        TextView txtWordCount = view.findViewById(R.id.txt_word_count);

//        LiveData<String> wordCount = Transformations.map(lyrics, text ->
//                text.split(" ").length + " words");
//        // Subscribe: whenever lyrics changes, show wordCount
//        wordCount.observe(getViewLifecycleOwner(), txtWordCount::setText); // text->txtWordCount.setText(text)

        // One observer: whenever the state changes, draw the whole screen from it
        viewModel.getUiState().observe(getViewLifecycleOwner(), ui -> {
            txtTitle.setText(ui.getTitle());
            if (ui.isLoading()) {
                txtLyrics.setText("Loading...");
            } else {
                txtLyrics.setText(ui.getLyrics() == null ? "" : ui.getLyrics());
            }
            txtWordCount.setText(ui.getSummary());
            btnLyrics.setEnabled(!ui.isLoading());       // can't tap Load twice while loading
        });

        btnLyrics.setOnClickListener(v -> viewModel.loadLyrics());

        btnFav.setOnClickListener(v -> {
            viewModel.toggleFavorite();

            Snackbar.make(view, "Added to favorites", Snackbar.LENGTH_LONG)
                    .setAnchorView(requireActivity().findViewById(R.id.bottom_nav))
                    .setAction("Undo", undo ->
                            Toast.makeText(requireContext(), "Removed", Toast.LENGTH_SHORT).show())
                    .show();
        });

        // Artist and description never change, so they come straight from the arguments
        SongDetailFragmentArgs args = SongDetailFragmentArgs.fromBundle(requireArguments());
        txtArtist.setText(args.getArtist());
        textDesc.setText(args.getDesc());
    }
}
