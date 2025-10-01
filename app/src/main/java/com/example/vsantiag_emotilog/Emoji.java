package com.example.vsantiag_emotilog;

// A simple class to hold and manage an emoji character
public class Emoji {
    private  String strEmoji;

    // Constructor to create a new Emoji object
    public Emoji(String strEmoji) {
        this.strEmoji = strEmoji;
    }

    // Updates the emoji to a new one
    public void changeEmoji(String newEmoji){
        this.strEmoji = newEmoji;
    }


    // Gets the current emoji string
    public String getStrEmoji() {
        return strEmoji;
    }
}