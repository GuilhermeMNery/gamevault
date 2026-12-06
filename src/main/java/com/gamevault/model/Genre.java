package com.gamevault.model;

public enum Genre {
    ACTION(4, "action", "Action"),
    ADVENTURE(3, "adventure", "Adventure"),
    ARCADE(11, "arcade", "Arcade"),
    BOARD_GAMES(28, "board-games", "Board Games"),
    CARD(17, "card", "Card"),
    CASUAL(40, "casual", "Casual"),
    EDUCATIONAL(34, "educational", "Educational"),
    FAMILY(19, "family", "Family"),
    FIGHTING(6, "fighting", "Fighting"),
    INDIE(51, "indie", "Indie"),
    MASSIVELY_MULTIPLAYER(59, "massively-multiplayer", "Massively Multiplayer"),
    PLATFORMER(83, "platformer", "Platformer"),
    PUZZLE(7, "puzzle", "Puzzle"),
    RACING(1, "racing", "Racing"),
    RPG(5, "role-playing-games-rpg", "RPG"),
    SHOOTER(2, "shooter", "Shooter"),
    SIMULATION(14, "simulation", "Simulation"),
    SPORTS(15, "sports", "Sports"),
    STRATEGY(10, "strategy", "Strategy");

    private final int id;
    private final String slug;
    private final String name;

    Genre(int id, String slug, String name) {
        this.id = id;
        this.slug = slug;
        this.name = name;
    }

    public Genre idToGenre(int id) {
        for (Genre genre : Genre.values()) {
            if (id == genre.id) {
                return genre;
            }
        }
        return null;
    }
}
