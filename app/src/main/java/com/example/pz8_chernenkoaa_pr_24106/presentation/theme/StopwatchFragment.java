package com.example.wskpolice;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import java.util.Locale;

public class StopwatchFragment extends Fragment {
    private int seconds = 0;
    private boolean running = false;
    private TextView timerText;
    private Handler handler = new Handler();

    private Runnable timerRunnable = new Runnable() {
        @Override
        public void run() {
            if (running) {
                seconds++;
                updateTimerText();
            }
            handler.postDelayed(this, 1000);
        }
    };

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_stopwatch, container, false);

        timerText = view.findViewById(R.id.timer_text);
        Button btnStart = view.findViewById(R.id.btn_start);
        Button btnPause = view.findViewById(R.id.btn_pause);
        Button btnReset = view.findViewById(R.id.btn_reset);

        btnStart.setOnClickListener(v -> {
            if (!running) {
                running = true;
                handler.post(timerRunnable);
            }
        });

        btnPause.setOnClickListener(v -> {
            running = false;
        });

        btnReset.setOnClickListener(v -> {
            running = false;
            seconds = 0;
            updateTimerText();
        });

        return view;
    }

    private void updateTimerText() {
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int secs = seconds % 60;

        String time = String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, secs);
        timerText.setText(time);
    }

    @Override
    public void onPause() {
        super.onPause();
        running = false;
    }
}