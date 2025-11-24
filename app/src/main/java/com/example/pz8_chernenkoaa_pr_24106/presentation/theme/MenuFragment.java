package com.example.wskpolice;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

public class MenuFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_menu, container, false);

        view.findViewById(R.id.btn_counter).setOnClickListener(v -> {
            ViewPager2 viewPager = requireActivity().findViewById(R.id.view_pager);
            viewPager.setCurrentItem(2); // Переход к счетчику
        });

        view.findViewById(R.id.btn_stopwatch).setOnClickListener(v -> {
            ViewPager2 viewPager = requireActivity().findViewById(R.id.view_pager);
            viewPager.setCurrentItem(3); // Переход к секундомеру
        });

        view.findViewById(R.id.btn_cases).setOnClickListener(v -> {
            ViewPager2 viewPager = requireActivity().findViewById(R.id.view_pager);
            viewPager.setCurrentItem(4); // Переход к делам
        });

        return view;
    }
}