package com.example.videoview;

import android.net.Uri;
import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    VideoView video1, video2, video3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind VideoViews
        video1 = findViewById(R.id.video1);
        video2 = findViewById(R.id.video2);
        video3 = findViewById(R.id.video3);

        // Set up paths
        Uri uri1 = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.samplevideo);
        Uri uri2 = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.samplevideo); // This one will autoplay
        Uri uri3 = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.samplevideo);







        // Set videos
        setupVideo(video1, uri1, false);
        setupVideo(video2, uri2, true);  // autoplay
        setupVideo(video3, uri3, false);
    }

    private void setupVideo(VideoView videoView, Uri uri, boolean autoplay) {
        videoView.setVideoURI(uri);
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        if (autoplay) {
            videoView.setOnPreparedListener(mp -> {
                videoView.start();
                mp.setLooping(true); // Optional: Loop the video
            });
        }
    }
}
