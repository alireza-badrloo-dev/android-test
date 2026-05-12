package com.example.myapplication2;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    public boolean isPlaying = false;
    public Handler handler;
    public Runnable runnable;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MediaPlayer mediaPlayer = MediaPlayer.create(this, R.raw.test2);
        SeekBar prg =findViewById(R.id.prg);
        prg.setMax(mediaPlayer.getDuration());
        prg.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser){
                    mediaPlayer.seekTo(progress);

                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
        handler = new Handler();
        runnable = new Runnable() {
            @Override
            public void run() {
                prg.setProgress(mediaPlayer.getCurrentPosition());
                handler.postDelayed(runnable,1000);
            }
        };

        ImageView btnPlay =findViewById(R.id.btnPlay);
        btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isPlaying == false){
                    mediaPlayer.start();
                    isPlaying = true;
                    btnPlay.setImageResource(R.drawable.icons8_pause_52px_1);
                    handler.post(runnable);
                }else {
                    mediaPlayer.pause();
                    isPlaying = false;
                    btnPlay.setImageResource(R.drawable.icons8_play_52px_1);
                }

            }
        });

    }
}