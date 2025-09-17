package com.example.myrecyclerviewdemo;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class MusicFragment extends Fragment {

    private static final String ARG_DATA = "data";
    private static final String ARG_IMAGE = "image";
    private static final String ARG_NAME = "name";
    private static final String ARG_ARTIST = "artist";

    private MediaPlayer mediaPlayer;
    private String data;
    private int imageRes;
    private String name;
    private String artist;

    public static MusicFragment newInstance(String data, int image, String name, String artist) {
        MusicFragment fragment = new MusicFragment();
        Bundle args = new Bundle();
        args.putString(ARG_DATA, data);
        args.putInt(ARG_IMAGE, image);
        args.putString(ARG_NAME, name);
        args.putString(ARG_ARTIST, artist);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            data = getArguments().getString(ARG_DATA);
            imageRes = getArguments().getInt(ARG_IMAGE);
            name = getArguments().getString(ARG_NAME);
            artist = getArguments().getString(ARG_ARTIST);
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_music, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        ImageView imageView = view.findViewById(R.id.imageview);
        TextView nameView = view.findViewById(R.id.name);
        TextView artistView = view.findViewById(R.id.artist);
        Button btnPlay = view.findViewById(R.id.btnPlay);
        Button btnStop = view.findViewById(R.id.btnStop);

        imageView.setImageResource(imageRes);
        nameView.setText(name);
        artistView.setText(artist);

        btnPlay.setOnClickListener(v -> {
            stopPlayer();
            mediaPlayer = MediaPlayer.create(getContext(), Uri.parse(data));
            mediaPlayer.start();
        });

        btnStop.setOnClickListener(v -> stopPlayer());
    }

    private void stopPlayer() {
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        stopPlayer();
    }
}
