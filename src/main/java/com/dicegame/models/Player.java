package com.dicegame.models;

/**
 * Represents a player in the dice game.
 * Encapsulates player state including name, score, and statistics.
 * Demonstrates encapsulation OOP principle.
 */
public class Player {
    private String name;
    private int score;
    private int totalRolls;
    private int gamesWon;
    private boolean isActive;

    /**
     * Creates a new player with the specified name.
     * @param name The player's display name
     */
    public Player(String name) {
        this.name = name;
        this.score = 0;
        this.totalRolls = 0;
        this.gamesWon = 0;
        this.isActive = false;
    }

    /**
     * Adds points to the player's current score.
     * @param points Points to add
     */
    public void addScore(int points) {
        if (points >= 0) {
            this.score += points;
        }
    }

    /**
     * Increments the total number of dice rolls for this player.
     */
    public void incrementRolls() {
        this.totalRolls++;
    }

    /**
     * Increments the number of games won by this player.
     */
    public void incrementWins() {
        this.gamesWon++;
    }

    /**
     * Resets the player's score to zero for a new game.
     */
    public void resetScore() {
        this.score = 0;
    }

    // Getters and Setters
    public String getName() { 
        return name; 
    }

    public void setName(String name) { 
        this.name = name; 
    }

    public int getScore() { 
        return score; 
    }

    public int getTotalRolls() { 
        return totalRolls; 
    }

    public int getGamesWon() { 
        return gamesWon; 
    }

    public boolean isActive() { 
        return isActive; 
    }

    public void setActive(boolean active) { 
        this.isActive = active; 
    }

    @Override
    public String toString() {
        return String.format("%s - Score: %d", name, score);
    }
}
