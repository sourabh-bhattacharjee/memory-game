package com.sourabh.projects.memorygame.memorygame.model;

public enum CardType {
    APPLE("🍎"),
    CAR("🚗"),
    DOG("🐶"),
    FOOTBALL("⚽"),
    MUSIC("🎵"),
    PIZZA("🍕"),
    STAR("⭐"),
    FIRE("🔥"),
    GAME("🎮"),
    BOOK("📚"),
    AIRPLANE("✈️"),
    BASKETBALL("🏀"),
    DICE("🎲"),
    GIFT("🎁"),
    DIAMOND("💎");

    private final String icon;

    CardType(String icon) {
        this.icon = icon;
    }

    public String getIcon() {
        return icon;
    }
}
