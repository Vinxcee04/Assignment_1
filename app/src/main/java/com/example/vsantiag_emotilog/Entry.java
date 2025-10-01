package com.example.vsantiag_emotilog;


import android.os.Build;

import androidx.annotation.RequiresApi;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@RequiresApi(api = Build.VERSION_CODES.O)
public class Entry {

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");
    public String Emoji;
    public long entryTime;

    public Entry(String strEmoji, long l) {
        Emoji = strEmoji;
        entryTime = l;

    }



    public String getEmoji() {
        return Emoji;
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public String getFormattedTime() {

        return Instant.ofEpochMilli(this.entryTime)
                    .atZone(ZoneId.systemDefault())
                    .format(TIME_FORMATTER);

        }

    }



