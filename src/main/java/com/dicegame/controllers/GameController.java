package com.dicegame.controllers;

import com.dicegame.models.*;
import com.dicegame.utils.Constants;
import java.util.*;

/**
 * Main game controller managing game state and logic.
 * Implements MVC pattern - Controller component.
 * Coordinates between models and views.
 */
public class GameController {
    private List<Player> players;
    private DiceSet diceSet;
    private int currentPlayerIndex;
    private int rollsRemaining;
    private int targetScore;
    private boolean gameActive;
    private int currentTurnScore;

    /**
     * Creates a new game controller with default settings.
     */
    public GameController() {
        this.players = new ArrayList<>();
        this.diceSet = new DiceSet();
        this.targetScore = Constants.DEFAULT_TARGET_SCORE;
        this.gameActive = false;
        this.currentTurnScore = 0;
    }

    /**
     * Starts a new game with the specified number of players.
     * @param numPlayers Number of players (2-6)
     */
    public void startNewGame(int numPlayers) {
        if (numPlayers < 2 || numPlayers > 6) {
            throw new IllegalArgumentException("Number of players must be between 2 and 6");
        }

        players.clear();
        for (int i = 1; i <= numPlayers; i++) {
            String name = "Player " + i;
            players.add(new Player(name));
        }

        currentPlayerIndex = 0;
        rollsRemaining = Constants.MAX_ROLLS_PER_TURN;
        gameActive = true;
        currentTurnScore = 0;
        updateActivePlayer();
    }

    /**
     * Rolls all unheld dice.
     */
    public void rollDice() {
        if (rollsRemaining > 0 && gameActive) {
            diceSet.rollUnheldDice();
            rollsRemaining--;
            getCurrentPlayer().incrementRolls();

            // Calculate current turn score
            currentTurnScore = ScoreCalculator.calculateScore(diceSet.getValues());
        }
    }

    /**
     * Ends the current player's turn and updates scores.
     */
    public void endTurn() {
        if (!gameActive) return;

        int score = ScoreCalculator.calculateScore(diceSet.getValues());
        getCurrentPlayer().addScore(score);

        // Check for winner
        if (getCurrentPlayer().getScore() >= targetScore) {
            gameActive = false;
            getCurrentPlayer().incrementWins();
        } else {
            nextPlayer();
        }
    }

    /**
     * Advances to the next player's turn.
     */
    private void nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        rollsRemaining = Constants.MAX_ROLLS_PER_TURN;
        currentTurnScore = 0;
        diceSet.releaseAllDice();
        updateActivePlayer();
    }

    /**
     * Updates which player is currently active.
     */
    private void updateActivePlayer() {
        for (int i = 0; i < players.size(); i++) {
            players.get(i).setActive(i == currentPlayerIndex);
        }
    }

    /**
     * Toggles the hold state of a specific die.
     * @param diceIndex Index of the die to toggle (0-4)
     */
    public void toggleDiceHold(int diceIndex) {
        if (diceIndex >= 0 && diceIndex < diceSet.getNumDice()) {
            Dice die = diceSet.getDice(diceIndex);
            if (die != null) {
                die.setHeld(!die.isHeld());
            }
        }
    }

    /**
     * Allows player to update their name.
     * @param playerIndex Index of player
     * @param newName New name for the player
     */
    public void updatePlayerName(int playerIndex, String newName) {
        if (playerIndex >= 0 && playerIndex < players.size() && newName != null && !newName.trim().isEmpty()) {
            players.get(playerIndex).setName(newName.trim());
        }
    }

    // Getters
    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public List<Player> getPlayers() { 
        return new ArrayList<>(players); 
    }

    public DiceSet getDiceSet() { 
        return diceSet; 
    }

    public int getRollsRemaining() { 
        return rollsRemaining; 
    }

    public boolean isGameActive() { 
        return gameActive; 
    }

    public int getTargetScore() { 
        return targetScore; 
    }

    public int getCurrentTurnScore() { 
        return currentTurnScore; 
    }

    public void setTargetScore(int targetScore) {
        if (targetScore > 0) {
            this.targetScore = targetScore;
        }
    }
}
