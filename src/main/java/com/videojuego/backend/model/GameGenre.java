package com.videojuego.backend.model;

public enum GameGenre {
    ACTION("Action"),
    ADVENTURE("Adventure"),
    RPG("RPG"),
    STRATEGY("Strategy"),
    SPORTS("Sports"),
    FPS("First-person Shooter"),
    SIMULATION("Simulation"),
    PLATFORMER("Platformer"),
    FIGHTING("Fighting"),
    OPEN_WORLD("Open World"),
    INDIE("Indie"),
    MULTIPLAYER("Multiplayer"),
    CASUAL("Casual"),
    HORROR("Horror"),
    SANDBOX("Sandbox"),
    UNKNOWN("Unknown");

    private final String displayName;

    GameGenre(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static GameGenre fromString(String text) {
        if (text == null || text.isBlank()) {
            return UNKNOWN;
        }

        String upperText = text.toUpperCase();

        for (GameGenre genre : values()) {
            if (genre.displayName.toUpperCase().equals(upperText)) {
                return genre;
            }
        }
        return UNKNOWN;
    }
}