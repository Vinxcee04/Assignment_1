package com.example.vsantiag_emotilog;


import android.os.Build;

import androidx.annotation.RequiresApi;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@RequiresApi(api = Build.VERSION_CODES.O)
// Represents a single emoji logged at a specific time
public class Entry {

    // Used to format the timestamp into a HH:mm:ss string.
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    public String Emoji;
    public long entryTime; // Time stored in milliseconds

    // Constructor to create a new log entry
    public Entry(String strEmoji, long l) {
        Emoji = strEmoji;
        entryTime = l;
    }

    public String getEmoji() {
        return Emoji;
    }

    // Returns the entry's time as a formatted string
    @RequiresApi(api = Build.VERSION_CODES.O)
    public String getFormattedTime() {
        // Converts the millisecond timestamp to a local time string
        return Instant.ofEpochMilli(this.entryTime)
                .atZone(ZoneId.systemDefault())
                .format(TIME_FORMATTER);
    }
}



