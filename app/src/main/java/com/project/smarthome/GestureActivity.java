package com.project.smarthome;

import androidx.appcompat.app.AppCompatActivity;


import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;

public class GestureActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gesture);

        VideoView videoView = (VideoView) findViewById(R.id.videoView);
        int resourceId = getIntent().getIntExtra("videoResourceId", -1);
        Log.d("GestureActivity", "Received video resource ID: " + resourceId);
        if (resourceId != -1) {
            String path = "android.resource://" + getPackageName() + "/" + resourceId;
            Uri uri = Uri.parse(path);
            videoView.setVideoURI(uri);

            videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mediaPlayer) {
                    mediaPlayer.start();
                }
            });

            videoView.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                @Override
                public boolean onError(MediaPlayer mp, int what, int extra) {
                    Log.e("GestureActivity", "Error playing video: " + what + ", " + extra);
                    return true;
                }
            });
        } else {
            Toast.makeText(this, "Video not found", Toast.LENGTH_LONG).show();
        }

        MediaController mediaController = new MediaController(this);
        videoView.setMediaController(mediaController);
        mediaController.setAnchorView(videoView);

        Button practiceButton = findViewById(R.id.practiceButton);
        practiceButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("GestureActivity", "Practice button clicked.");
                Intent intent = new Intent(GestureActivity.this, RecordGestureActivity.class);
                Log.d("GestureActivity", "Intent to start activity: " + RecordGestureActivity.class.toString());
                startActivity(intent);
            }
        });
        videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mp) {

                Toast.makeText(GestureActivity.this, "Video playback completed.", Toast.LENGTH_SHORT).show();
            }
        });

    }
}