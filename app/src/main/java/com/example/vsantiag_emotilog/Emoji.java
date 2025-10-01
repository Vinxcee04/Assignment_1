package com.example.vsantiag_emotilog;

public class Emoji {
    private  String strEmoji;

    public Emoji(String strEmoji) {
        this.strEmoji = strEmoji;
    }

    public void changeEmoji(String newEmoji){
        this.strEmoji = newEmoji;
    }



    public String getStrEmoji() {
        return strEmoji;
    }
}
