package com.example.myrecyclerviewdemo;

import android.graphics.Color;
import android.media.MediaPlayer;
import android.net.Uri;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

public class MusicItemBinder {

    private static MediaPlayer mediaPlayer = null;
    private static int currentlyPlayingPosition = -1;

    public static void bind(
            MyViewHolder holder,
            Item item,
            int position,
            RecyclerView.Adapter<MyViewHolder> adapter
    ) {

        holder.nameView.setText(item.getName());
        holder.artistView.setText(item.getArtist());
        holder.imageView.setImageResource(item.getImage());

        RelativeLayout root = holder.itemView.findViewById(R.id.itemRoot);

        if (position == currentlyPlayingPosition) {
            root.setBackgroundColor(Color.parseColor("#A5D6A7"));
        } else {
            root.setBackgroundColor(Color.TRANSPARENT);
        }

        holder.itemView.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            if (currentlyPlayingPosition == pos) {
                stopPlayer();
                currentlyPlayingPosition = -1;
                adapter.notifyItemChanged(pos, "background");
                return;
            }

            stopPlayer();

            mediaPlayer = MediaPlayer.create(holder.itemView.getContext(), Uri.parse(item.getData()));

            if (mediaPlayer != null) {
                mediaPlayer.start();

                if (currentlyPlayingPosition != -1) adapter.notifyItemChanged(currentlyPlayingPosition, "background");
                currentlyPlayingPosition = pos;
                adapter.notifyItemChanged(currentlyPlayingPosition, "background");

                mediaPlayer.setOnCompletionListener(mp -> {
                    stopPlayer();
                    adapter.notifyItemChanged(currentlyPlayingPosition,"background");
                    currentlyPlayingPosition = -1;
                });
            }
        });

        holder.itemView.findViewById(R.id.btnOpen).setOnClickListener(v -> {
            stopPlayer();

            ((FragmentActivity) holder.itemView.getContext())
                    .getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.main_container, MusicFragment.newInstance(
                            item.getData(),
                            item.getImage(),
                            item.getName(),
                            item.getArtist()
                    ))
                    .addToBackStack(null)
                    .commit();
        });
    }

    private static void stopPlayer() {
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
