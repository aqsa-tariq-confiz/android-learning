package com.example.taskmanager;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

//public class SongAdapter extends RecyclerView.Adapter<SongAdapter.SongViewHolder> {
public class SongAdapter extends ListAdapter<Song, SongAdapter.SongViewHolder>{

    public interface OnSongClickListener{
        void onSongClick(Song song);
    }
    private final OnSongClickListener listener;

    public SongAdapter(OnSongClickListener listener){
        super(DIFF_CALLBACK);
        this.listener = listener;
    }

    private static final DiffUtil.ItemCallback<Song> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<Song>() {
                @Override
                public boolean areItemsTheSame(@NonNull Song oldSong, @NonNull Song newSong) {
                    return oldSong.getId() == newSong.getId();        // same item? (the key)
                }

                @Override
                public boolean areContentsTheSame(@NonNull Song oldSong, @NonNull Song newSong) {
                    return oldSong.getTitle().equals(newSong.getTitle())
                            && oldSong.getArtist().equals(newSong.getArtist());   // same data?
                }
            };

    static class SongViewHolder extends RecyclerView.ViewHolder {
        final TextView txtTitle;
        final TextView txtArtist;

        SongViewHolder(View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txt_title);
            txtArtist = itemView.findViewById(R.id.txt_artist);
        }
    }

    // Question 2: "Make a new empty row."
    @Override
    public SongViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Log.d("onCreateViewHolder", "CREATE row");
        View row = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_song, parent, false);
        return new SongViewHolder(row);
    }

    // Question 3: "Put position N's data into this row."
    @Override
    public void onBindViewHolder(SongViewHolder holder, int position) {
        Log.d("SongAdapter", "BIND position " + position);
//        Song song = songs.get(position);
        Song song = getItem(position);
        holder.txtTitle.setText(song.getTitle());
        holder.txtArtist.setText(song.getArtist());
        holder.itemView.setOnClickListener(v->listener.onSongClick(song));
    }

}
