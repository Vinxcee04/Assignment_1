package com.example.vsantiag_emotilog.ui.notifications;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.vsantiag_emotilog.Emoji;
import com.example.vsantiag_emotilog.Entry;
import com.example.vsantiag_emotilog.MainActivity;
import com.example.vsantiag_emotilog.Summary;
import com.example.vsantiag_emotilog.databinding.FragmentNotificationsBinding;
import com.example.vsantiag_emotilog.summaryContainer;

import java.util.ArrayList;

public class NotificationsFragment extends Fragment {

    private FragmentNotificationsBinding binding;
    private ArrayAdapter<String> logsAdapter;


    @RequiresApi(api = Build.VERSION_CODES.O)
    // Sets up the view and loads the data
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        // Standard view binding setup
        NotificationsViewModel notificationsViewModel =
                new ViewModelProvider(this).get(NotificationsViewModel.class);
        binding = FragmentNotificationsBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // Get data from the main activity
        MainActivity activity = (MainActivity) requireActivity();
        ArrayList<Entry> logs = activity.getLogs();
        Summary summary = activity.getSummary();

        // Format logs and create the list adapter
        ArrayList<String> displayLogs = new ArrayList<>();
        for (Entry entry : logs) {
            String tempEmoji = entry.getEmoji();
            displayLogs.add(tempEmoji + " at " + entry.getFormattedTime());
        }
        logsAdapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_list_item_1,
                displayLogs
        );

        // Format the summary and create its list adapter
        ArrayList<String> displaySummary = new ArrayList<>();
        for (summaryContainer sumContainer : summary.getArray()) {
            displaySummary.add(sumContainer.getEmoji() + " = " + sumContainer.getCount() + " on " + sumContainer.getDateTime());
        }
        ArrayAdapter<String> summaryAdapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_list_item_1,
                displaySummary
        );

        // Attach the adapters to the ListViews
        binding.logsListView.setAdapter(logsAdapter);
        binding.summaryListView.setAdapter(summaryAdapter);


        return root;
    }



    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Clean up binding to prevent leaks
        binding = null;
    }
}