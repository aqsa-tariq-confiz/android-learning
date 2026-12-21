package com.example.taskmanager;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.NavDirections;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SongListFragment extends Fragment {
    public SongListFragment(){
        super(R.layout.fragment_song_list);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recycler = view.findViewById(R.id.recycler_songs);
        ProgressBar progress = view.findViewById(R.id.progress);
        TextView txtError = view.findViewById(R.id.txt_error);

        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        SongAdapter adapter = new SongAdapter(song -> {
            NavDirections action = SongListFragmentDirections
                    .actionListToDetail(song.getTitle(), song.getArtist(), song.getDesc());
            NavHostFragment.findNavController(this).navigate(action);
        });
        recycler.setAdapter(adapter);

        SongRepository repository = new SongRepository(
                ApiClient.getApi(),
                AppDatabase.get(requireContext()).songDao());

        SongListViewModel viewModel = new ViewModelProvider(this,
                new SongListViewModelFactory(repository))
                .get(SongListViewModel.class);

        viewModel.getSongs().observe(getViewLifecycleOwner(), result -> {
            progress.setVisibility(result.status == Result.Status.LOADING ? View.VISIBLE : View.GONE);
            txtError.setVisibility(result.status == Result.Status.ERROR ? View.VISIBLE : View.GONE);

            if (result.status == Result.Status.SUCCESS) {
                adapter.submitList(result.data);
            } else if (result.status == Result.Status.ERROR) {
                txtError.setText(result.error);
            }
        });

//        List<Song> songs = new ArrayList<>();
//        for (int i = 0; i < 100; i++) {
//            songs.add(new Song(i, "Song " + i, "Artist " + i, "Desc" + i));
//        }
//
//        RecyclerView recycler = view.findViewById(R.id.recycler_songs);
//        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));



//        SongAdapter adapter = new SongAdapter(song ->
//                NavHostFragment.findNavController(this).navigate(
//                        SongListFragmentDirections.actionListToDetail(song.getTitle(), song.getArtist())));

        //with Safe Args
//        SongAdapter adapter = new SongAdapter(song -> {
//            NavDirections action = SongListFragmentDirections.actionListToDetail(song.getTitle(), song.getArtist(), song.getDesc());
//            NavHostFragment.findNavController(this).navigate(action);
//        });
//
//        recycler.setAdapter(adapter);
//        adapter.submitList(songs);

//        SongAdapter adapter = new SongAdapter(song ->
//                getParentFragmentManager()
//                        .beginTransaction()
//                        .replace(R.id.main, SongDetailFragment.newInstance(song))
//
//                        .commit());


        // Load real songs from the public iTunes Search API, then replace the placeholder list
//        ApiClient.getApi().searchSongs("coldplay", "song", 20).enqueue(new Callback<SearchResponseDto>() {
//            @Override
//            public void onResponse(@NonNull Call<SearchResponseDto> call, @NonNull Response<SearchResponseDto> response) {
//                SearchResponseDto body = response.body();
//                if (response.isSuccessful() && body != null && body.results != null) {
//                    List<Song> apiSongs = new ArrayList<>();
//                    for (TrackDto track : body.results) {
//                        Log.d("Api", track.trackName + " - " + track.artistName);
//                        // DTO (shape of the JSON) -> Song (shape the app uses)
//                        // Safe Args crashes on null text, so missing values become ""
//                        String album = track.collectionName == null ? "" : track.collectionName;
//                        apiSongs.add(new Song((int) track.trackId, track.trackName, track.artistName, album));
//                    }
//                    adapter.submitList(apiSongs);
//                } else {
//                    Log.d("Api", "Server error: " + response.code());
//                }
//            }

//            @Override
//            public void onFailure(@NonNull Call<SearchResponseDto> call, @NonNull Throwable t) {
//                Log.d("Api", "Network failure: " + t.getMessage());
//                if (isAdded()) {        // the screen may already be closed
//                    Toast.makeText(requireContext(), "Could not load songs", Toast.LENGTH_SHORT).show();
//                }
//            }
//        });
    }

}
