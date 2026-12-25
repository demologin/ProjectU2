package com.istovb.quest.model;

import lombok.Data;

@Data
public class PageData {
    private String playerName = "";
    private String questionText = "";
    private String leftOption = "";
    private String rightOption = "";
    private String resultText = "";
    private int gamesPlayed = 0;
    private boolean win = false;

    public boolean isWin() {
        return win;
    }
}
