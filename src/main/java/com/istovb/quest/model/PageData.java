package com.istovb.quest.model;

import lombok.Data;

@Data
public class PageData {
    private String playerName;
    private String questionText;
    private String leftOption;
    private String rightOption;
    private String resultText;
    private int gamesPlayed;
    private boolean isWin;
}
