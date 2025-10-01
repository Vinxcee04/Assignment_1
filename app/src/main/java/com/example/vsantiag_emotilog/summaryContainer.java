package com.example.vsantiag_emotilog;

import android.os.Build;

import androidx.annotation.RequiresApi;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RequiresApi(api = Build.VERSION_CODES.O)
public class summaryContainer{
    String emoji;
    int count;
    private LocalDateTime dateTime;

    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy");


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

    public String getDateTime() {

        return dateTime.format(formatter);
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
}
