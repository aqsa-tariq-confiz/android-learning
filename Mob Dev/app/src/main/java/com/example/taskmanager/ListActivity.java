package com.example.taskmanager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class ListActivity extends AppCompatActivity {
    private NavController navController;
    private AppBarConfiguration appBarConfiguration;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);                         // "this toolbar is my app bar"



        NavHostFragment navHostFragment = (NavHostFragment)
                getSupportFragmentManager().findFragmentById(R.id.nav_host);
        navController = navHostFragment.getNavController();   // get the router

        appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.songListFragment, R.id.settingsFragment).build();

        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);   // titles + up arrow, automatic


        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);
        NavigationUI.setupWithNavController(bottomNav, navController);     // tabs ↔ screens





        // Pad the fragment container by the system bar sizes, so EVERY fragment
        // shown inside it (list, detail, ...) stays clear of the status/nav bars.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        //multile type

//        RecyclerView recycler = findViewById(R.id.main);
//        recycler.setLayoutManager(new LinearLayoutManager(this));
//
//        List<Object> items = new ArrayList<>();
//        for(int i=0;i<1000;i++){
//            if (i % 10 == 0) {
//                items.add("Songs " + i + " to " + (i + 9));     // a header before every 10 songs
//            }
//            items.add(new Song(i, "Song " + i, "Artist " + i));
//        }
//        recycler.setAdapter(new SectionAdapter(items, new SectionAdapter.OnItemClickListener() {
//            @Override
//            public void onSongClick(Song song) {
//                Toast.makeText(ListActivity.this, "Clicked: " + song.getTitle(), Toast.LENGTH_SHORT).show();
//            }
//
//            @Override
//            public void onHeaderClick(String txt) {
//                Toast.makeText(ListActivity.this, "Header: " + txt, Toast.LENGTH_SHORT).show();
//            }
//        }));

        //ListAdapter & DiffUtil **********************************************
//        List<Song> songs = new ArrayList<>();
//        for (int i = 0; i < 1000; i++) {
//            songs.add(new Song(i, "Song " + i, "Artist " + i));
//        }
//
//        // 2. Find the list and set its layout
//        RecyclerView recycler = findViewById(R.id.main);
//        recycler.setLayoutManager(new LinearLayoutManager(this));
//
//        // 3. Adapter with the click callback
//        SongAdapter adapter = new SongAdapter(song  ->
//                Toast.makeText(this, song.getTitle(), Toast.LENGTH_SHORT).show());
//        recycler.setAdapter(adapter);
//        adapter.submitList(songs);
//
//        // 4. The DiffUtil test: here, at the END of onCreate
//        recycler.postDelayed(() -> {
//            List<Song> updated = new ArrayList<>(songs);
//            updated.set(2, new Song(2, "Song 2 (renamed)", "Artist 2"));
//            updated.remove(4);
//            adapter.submitList(updated);
//        }, 3000);


//        String[] titles  = {"Blinding Lights", "Levitating", "Shape of You", "Perfect", "Believer"};
//        String[] artists = {"The Weeknd", "Dua Lipa", "Ed Sheeran", "Ed Sheeran", "Imagine Dragons"};


// RecyclerView LIST **************************************************************************
//        // 1. The data
//        List<Song> songs = new ArrayList<>();
//        for (int i = 0; i < 20; i++) {
//            songs.add(new Song("Song " + i, "Artist " + i));
//        }
//
//// 2. Find the list on the screen
//        RecyclerView recycler = findViewById(R.id.main);
//
//// 3. How to arrange rows: a vertical list
//        recycler.setLayoutManager(new LinearLayoutManager(this));
//
//// 4. Connect the data through the adapter
//        recycler.setAdapter(new SongAdapter(songs, song->
//                Toast.makeText(this, "Clicked:"+ song.getTitle(), Toast.LENGTH_SHORT).show()
//                ));

//Linear Layout List ***********************************************************

//        LinearLayout container = findViewById(R.id.list_container);
//        LayoutInflater inflater = getLayoutInflater();
//
//        for(int i=0; i<titles.length;i++){
//
//            View row = inflater.inflate(R.layout.item_song, container, false);
//            TextView textTitle = row.findViewById(R.id.txt_title);
//            TextView textArtist = row.findViewById(R.id.txt_artist);
//            textTitle.setText(titles[i]);
//            textArtist.setText(artists[i]);
//
//            container.addView(row);
//        }
//
    }
    @Override
    public boolean onSupportNavigateUp() {                     // called when the ← arrow is tapped
        return NavigationUI.navigateUp(navController, appBarConfiguration) ||
                super.onSupportNavigateUp();
    }
}