package com.sourabh.projects.memorygame.memorygame.model;

import lombok.Data;

import java.util.UUID;

@Data
public class Card {

    private String id;
    private CardType cardType;

    private boolean flipped;
    private boolean matched;

    public Card(CardType type) {
        this.id = UUID.randomUUID().toString();
        this.cardType = type;
    }
}
