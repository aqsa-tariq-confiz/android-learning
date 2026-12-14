package com.example.taskmanager;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.NavDirections;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class SongListFragment extends Fragment {
    public SongListFragment(){
        super(R.layout.fragment_song_list);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        List<Song> songs = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            songs.add(new Song(i, "Song " + i, "Artist " + i, "Desc" + i));
        }

        RecyclerView recycler = view.findViewById(R.id.recycler_songs);
        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));



//        SongAdapter adapter = new SongAdapter(song ->
//                NavHostFragment.findNavController(this).navigate(
//                        SongListFragmentDirections.actionListToDetail(song.getTitle(), song.getArtist())));

        //with Safe Args
        SongAdapter adapter = new SongAdapter(song -> {
            NavDirections action = SongListFragmentDirections.actionListToDetail(song.getTitle(), song.getArtist(), song.getDesc());
            NavHostFragment.findNavController(this).navigate(action);
        });

        recycler.setAdapter(adapter);
        adapter.submitList(songs);

//        SongAdapter adapter = new SongAdapter(song ->
//                getParentFragmentManager()
//                        .beginTransaction()
//                        .replace(R.id.main, SongDetailFragment.newInstance(song))
//
//                        .commit());
    }
}
