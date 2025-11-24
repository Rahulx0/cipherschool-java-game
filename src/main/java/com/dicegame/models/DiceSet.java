package com.dicegame.models;

/**
 * Represents a set of 5 dice used in the game.
 * Manages rolling and holding of multiple dice.
 */
public class DiceSet {
    private static final int NUM_DICE = 5;
    private Dice[] dice;

    /**
     * Creates a new set of 5 dice.
     */
    public DiceSet() {
        dice = new Dice[NUM_DICE];
        for (int i = 0; i < NUM_DICE; i++) {
            dice[i] = new Dice();
        }
    }

    /**
     * Rolls all unheld dice in the set.
     */
    public void rollUnheldDice() {
        for (Dice die : dice) {
            die.roll();
        }
    }

    /**
     * Releases all dice (unholds them).
     */
    public void releaseAllDice() {
        for (Dice die : dice) {
            die.setHeld(false);
        }
    }

    /**
     * Gets the values of all dice as an array.
     * @return Array of dice values
     */
    public int[] getValues() {
        int[] values = new int[NUM_DICE];
        for (int i = 0; i < NUM_DICE; i++) {
            values[i] = dice[i].getValue();
        }
        return values;
    }

    /**
     * Gets a specific die from the set.
     * @param index Index of the die (0-4)
     * @return The die at the specified index
     */
    public Dice getDice(int index) {
        if (index >= 0 && index < NUM_DICE) {
            return dice[index];
        }
        return null;
    }

    /**
     * Gets the number of dice in the set.
     * @return Number of dice
     */
    public int getNumDice() {
        return NUM_DICE;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Dice: [");
        for (int i = 0; i < NUM_DICE; i++) {
            sb.append(dice[i].getValue());
            if (i < NUM_DICE - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
