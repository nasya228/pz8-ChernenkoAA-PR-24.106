package com.example.wskpolice;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class CounterFragment extends Fragment {
    private int count = 0;
    private TextView countText;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_counter, container, false);

        countText = view.findViewById(R.id.count_text);
        Button btnIncrease = view.findViewById(R.id.btn_increase);
        Button btnDecrease = view.findViewById(R.id.btn_decrease);

        btnIncrease.setOnClickListener(v -> {
            count++;
            updateCountText();
        });

        btnDecrease.setOnClickListener(v -> {
            count--;
            updateCountText();
        });

        return view;
    }

    private void updateCountText() {
        countText.setText(String.valueOf(count));
    }
}