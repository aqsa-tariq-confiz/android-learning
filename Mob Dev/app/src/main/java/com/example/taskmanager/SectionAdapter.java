package com.example.taskmanager;


import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SectionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder >{
    private static final String TAG= "SectionAdapter";
    private static final int TYPE_HEADER = 0;
    private static final int TYPE_SONG = 1;
    public interface OnItemClickListener{
        void onSongClick(Song song);
        void onHeaderClick(String txt);
    }

    private final List<Object> items;      // holds both Strings (headers) and Songs
    private final OnItemClickListener listener;

    public SectionAdapter(List<Object> items, OnItemClickListener listener){
        this.items = items;
        this.listener = listener;
    }

    // Question 4: "What type is position N?"
    @Override
    public int getItemViewType(int position) {
        if (items.get(position) instanceof String) {
            return TYPE_HEADER;
        }
        return TYPE_SONG;
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Log.d(TAG, "CREATE row of type " + viewType);
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        if (viewType == TYPE_HEADER) {
            return new HeaderViewHolder(inflater.inflate(R.layout.item_header, parent, false));
        }
        return new SongAdapter.SongViewHolder(inflater.inflate(R.layout.item_song, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Object item = items.get(position);
        if (holder instanceof HeaderViewHolder) {
            HeaderViewHolder headerHolder = (HeaderViewHolder) holder;
            String header = (String) item;
            headerHolder.txtHeader.setText(header);
            headerHolder.itemView.setOnClickListener(v -> listener.onHeaderClick(header));
        } else {
            SongAdapter.SongViewHolder songHolder = (SongAdapter.SongViewHolder) holder;
            Song song = (Song) item;
            songHolder.txtTitle.setText(song.getTitle());
            songHolder.txtArtist.setText(song.getArtist());
            songHolder.itemView.setOnClickListener(v->listener.onSongClick(song));
        }
    }

    static class HeaderViewHolder extends RecyclerView.ViewHolder {
        final TextView txtHeader;

        HeaderViewHolder(View itemView) {
            super(itemView);
            txtHeader = itemView.findViewById(R.id.txt_header);
        }
    }

}
