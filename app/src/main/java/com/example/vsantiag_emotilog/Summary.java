package com.example.vsantiag_emotilog;

import android.os.Build;
import android.util.Log;

import androidx.annotation.RequiresApi;

import java.util.ArrayList;

public class Summary {
    private ArrayList<summaryContainer> listSum ;


    public Summary(){
        this.listSum = new ArrayList<summaryContainer>();
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public void addEmoji(String emoji){
        for (summaryContainer container : listSum) {
            if (container.getEmoji().equals(emoji)) {
                container.addCount();
                return;
            }
        }

        summaryContainer newContainer = new summaryContainer();
        newContainer.setEmoji(emoji);
        listSum.add(newContainer);
        Log.d("SummaryDebug", "Added new emoji " + emoji + " with count = 1");
    }

    public ArrayList<summaryContainer> getArray(){
        return listSum;
    }



}
