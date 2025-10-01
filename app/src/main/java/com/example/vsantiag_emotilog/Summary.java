package com.example.vsantiag_emotilog;

import android.os.Build;
import android.util.Log;

import androidx.annotation.RequiresApi;

import java.util.ArrayList;

// Manages a summary of emoji counts
public class Summary {
    private ArrayList<summaryContainer> listSum;

    // Initializes the summary list
    public Summary(){
        this.listSum = new ArrayList<summaryContainer>();
    }

    // Adds an emoji to the summary. If the emoji already exists, its count is incremented
    // Otherwise a new entry is created for it
    @RequiresApi(api = Build.VERSION_CODES.O)
    public void addEmoji(String emoji){
        // First, check if we already have an entry for this emoji.
        for (summaryContainer container : listSum) {
            if (container.getEmoji().equals(emoji)) {
                // If so, just increment its count and we're done.
                container.addCount();
                return;
            }
        }


        summaryContainer newContainer = new summaryContainer();
        newContainer.setEmoji(emoji);
        listSum.add(newContainer);
        Log.d("SummaryDebug", "Added new emoji " + emoji + " with count = 1");
    }

    // Getter for the list of summary containers
    public ArrayList<summaryContainer> getArray(){
        return listSum;
    }
}
