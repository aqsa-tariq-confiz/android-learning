package com.example.taskmanager;

import android.os.Bundle;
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
}
