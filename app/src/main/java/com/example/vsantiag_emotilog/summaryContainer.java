package com.example.vsantiag_emotilog;

import android.os.Build;

import androidx.annotation.RequiresApi;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RequiresApi(api = Build.VERSION_CODES.O)
// A container to hold the summary data for a single emoji type
public class summaryContainer{
    String emoji;
    int count;
    private LocalDateTime dateTime;

    // Formatter to make the date look nice ie "Monday, October 27, 2025
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy");

    // When a new container is created, it starts with a count of 1
    public summaryContainer(){
        this.count = 1;
        this.dateTime = LocalDateTime.now();
    }

    // Standard setters and getters for the emoji, count, and date
    public void setEmoji(String aEmoji){
        emoji = aEmoji;
    }

    public String getEmoji() {
        return emoji;
    }

    public void addCount(){
        count++;
    }

    public int getCount(){
        return count;
    }

    // Returns the date as a formatted string
    public String getDateTime() {
        return dateTime.format(formatter);
    }


}