package com.dicegame.models;

import java.util.Random;

/**
 * Represents a single die in the game.
 * Can be rolled to generate random values 1-6.
 * Can be held to prevent re-rolling.
 */
public class Dice {
    private int value;
    private boolean isHeld;
    private static final Random random = new Random();
    private static final int MIN_VALUE = 1;
    private static final int MAX_VALUE = 6;

    /**
     * Creates a new die with initial value of 1.
     */
    public Dice() {
        this.value = 1;
        this.isHeld = false;
    }

    /**
     * Rolls the die to generate a random value between 1 and 6.
     * Will not roll if the die is currently held.
     */
    public void roll() {
        if (!isHeld) {
            this.value = random.nextInt(MAX_VALUE) + MIN_VALUE;
        }
    }

    /**
     * Gets the current value of the die.
     * @return Current die value (1-6)
     */
    public int getValue() { 
        return value; 
    }

    /**
     * Checks if the die is currently held.
     * @return true if held, false otherwise
     */
    public boolean isHeld() { 
        return isHeld; 
    }

    /**
     * Sets the held state of the die.
     * @param held true to hold the die, false to release it
     */
    public void setHeld(boolean held) { 
        this.isHeld = held; 
    }

    /**
     * Manually sets the die value (for testing purposes).
     * @param value The value to set (1-6)
     */
    public void setValue(int value) { 
        if (value >= MIN_VALUE && value <= MAX_VALUE) {
            this.value = value;
        }
    }

    @Override
    public String toString() {
        return String.valueOf(value) + (isHeld ? " (Held)" : "");
    }
}
