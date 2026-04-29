package com.sourabh.projects.memorygame.memorygame.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
public class Player {
    private String PlayerId;
    private String PlayerName;
    private int PlayerScore;

    public Player(String playerName) {
        PlayerId = UUID.randomUUID().toString();
        PlayerName = playerName;
        PlayerScore = 0;
    }
}
