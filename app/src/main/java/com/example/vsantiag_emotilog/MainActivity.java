package com.example.vsantiag_emotilog;

import android.os.Build;
import android.os.Bundle;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.vsantiag_emotilog.databinding.ActivityMainBinding;

import java.util.ArrayList;

// The main screen of the app, which holds the data and manages the navigation
public class MainActivity extends AppCompatActivity {

    // App-wide data: view binding, a list of all entries, and a summary object
    private ActivityMainBinding binding;
    private ArrayList<Entry> logs = new ArrayList<>();
    private Summary summary = new Summary();

    // Getter for the summary object
    public Summary getSummary() {
        return summary;
    }

    // Adds a new emoji entry to our log list and updates the summary
    @RequiresApi(api = Build.VERSION_CODES.O)
    public void addEntry(Emoji emoji){
        logs.add(new Entry(emoji.getStrEmoji(),System.currentTimeMillis()));
        summary.addEmoji(emoji.getStrEmoji());
    }

    // Getter for the list of all log entries
    public ArrayList<Entry> getLogs(){
        return logs;
    }


    //  app starts up
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Standard setup to inflate the layout with view binding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        // Boilerplate code to set up the bottom navigation bar with its fragments
        BottomNavigationView navView = findViewById(R.id.nav_view);
        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.navigation_home, R.id.navigation_dashboard, R.id.navigation_notifications)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_main);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(binding.navView, navController);
    }
}