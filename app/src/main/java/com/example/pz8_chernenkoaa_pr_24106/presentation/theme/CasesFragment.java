package com.example.wskpolice;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class CasesFragment extends Fragment {
    private int casesCount = 5; // Начальное количество дел

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cases, container, false);

        TextView casesText = view.findViewById(R.id.cases_count);
        casesText.setText(String.valueOf(casesCount));

        return view;
    }
}