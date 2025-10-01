package com.example.vsantiag_emotilog;

import android.os.Build;

import androidx.annotation.RequiresApi;

import java.time.LocalDateTime;

public class summaryContainer{
    String emoji;
    int count;
    private LocalDateTime dateTime;

    @RequiresApi(api = Build.VERSION_CODES.O)
    public summaryContainer(){
        this.count = 1;
        this.dateTime = LocalDateTime.now();
    }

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

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
}
