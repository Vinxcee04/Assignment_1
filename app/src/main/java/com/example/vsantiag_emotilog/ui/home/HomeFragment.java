package com.example.vsantiag_emotilog.ui.home;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.vsantiag_emotilog.Emoji;
import com.example.vsantiag_emotilog.MainActivity;
import com.example.vsantiag_emotilog.databinding.FragmentHomeBinding;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;

    private Emoji happyEmoji = new Emoji("\uD83D\uDE01");
    private Emoji laughingEmoji = new Emoji("\uD83D\uDE02");
    private Emoji inLoveEmoji = new Emoji("\uD83D\uDE0D");
    private Emoji madEmoji = new Emoji("\uD83D\uDE21");
    private Emoji kissEmoji = new Emoji("\uD83D\uDE18");
    private Emoji shockedEmoji = new Emoji("\uD83D\uDE31");
    private  Emoji hotEmoji = new Emoji("\uD83E\uDD75");

    private Emoji disgustedEmoji = new Emoji("\uD83E\uDD22");

    private Emoji sadEmoji = new Emoji("\uD83D\uDE1E");






    @RequiresApi(api = Build.VERSION_CODES.O)
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        HomeViewModel homeViewModel =
                new ViewModelProvider(this).get(HomeViewModel.class);

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        //initializes binding
        final TextView textView = binding.textHome;
        homeViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);

        // uses binding find button
        // set buttons to emojis
        binding.button.setText(happyEmoji.getStrEmoji());
        binding.button2.setText(laughingEmoji.getStrEmoji());
        binding.button3.setText(inLoveEmoji.getStrEmoji());
        binding.button4.setText(madEmoji.getStrEmoji());
        binding.button5.setText(kissEmoji.getStrEmoji());
        binding.button6.setText(shockedEmoji.getStrEmoji());
        binding.button7.setText(hotEmoji.getStrEmoji());
        binding.button8.setText(disgustedEmoji.getStrEmoji());
        binding.button9.setText(sadEmoji.getStrEmoji());


        //  Used require activity, prevents null pointers exceptions
        MainActivity activity = (MainActivity) requireActivity();

        // Set onclick listeners for all the buttons
        binding.button.setOnClickListener(v -> activity.addEntry(happyEmoji));
        binding.button2.setOnClickListener(v -> activity.addEntry(laughingEmoji));
        binding.button3.setOnClickListener(v -> activity.addEntry(inLoveEmoji));
        binding.button4.setOnClickListener(v -> activity.addEntry(madEmoji));
        binding.button5.setOnClickListener(v -> activity.addEntry(kissEmoji));
        binding.button6.setOnClickListener(v -> activity.addEntry(shockedEmoji));
        binding.button7.setOnClickListener(v -> activity.addEntry(hotEmoji));
        binding.button8.setOnClickListener(v -> activity.addEntry(disgustedEmoji));
        binding.button9.setOnClickListener(v -> activity.addEntry(sadEmoji));





        return root;


    }



    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}