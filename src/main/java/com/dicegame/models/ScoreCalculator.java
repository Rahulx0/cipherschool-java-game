package com.dicegame.models;

import java.util.*;

/**
 * Calculates scores based on dice combinations.
 * Implements the game's scoring rules and combo detection.
 * Demonstrates abstraction and algorithm implementation.
 */
public class ScoreCalculator {

    /**
     * Calculates the score for a given set of dice values.
     * @param diceValues Array of 5 dice values
     * @return Total score for the combination
     */
    public static int calculateScore(int[] diceValues) {
        if (diceValues == null || diceValues.length != 5) {
            return 0;
        }

        // Count occurrences of each die value
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : diceValues) {
            counts.put(value, counts.getOrDefault(value, 0) + 1);
        }

        // Check for five of a kind (highest score)
        if (counts.containsValue(5)) {
            return 5000;
        }

        // Check for four of a kind
        if (counts.containsValue(4)) {
            return 2000;
        }

        // Check for straight (1-2-3-4-5 or 2-3-4-5-6)
        if (isStraight(diceValues)) {
            return 1500;
        }

        // Check for full house (3 of one kind + 2 of another)
        if (counts.containsValue(3) && counts.containsValue(2)) {
            return 750;
        }

        // Check for three of a kind
        if (counts.containsValue(3)) {
            return 1000;
        }

        // Check for two pairs
        if (countPairs(counts) == 2) {
            return 500;
        }

        // Count individual scoring dice (1s and 5s)
        int score = 0;
        score += counts.getOrDefault(1, 0) * 100;  // Each 1 is worth 100
        score += counts.getOrDefault(5, 0) * 50;   // Each 5 is worth 50

        return score;
    }

    /**
     * Checks if the dice form a straight (consecutive values).
     * @param values Array of dice values
     * @return true if straight, false otherwise
     */
    private static boolean isStraight(int[] values) {
        int[] sorted = values.clone();
        Arrays.sort(sorted);

        // Check for 1-2-3-4-5
        boolean isLowStraight = Arrays.equals(sorted, new int[]{1, 2, 3, 4, 5});

        // Check for 2-3-4-5-6
        boolean isHighStraight = Arrays.equals(sorted, new int[]{2, 3, 4, 5, 6});

        return isLowStraight || isHighStraight;
    }

    /**
     * Counts the number of pairs in the dice.
     * @param counts Map of value counts
     * @return Number of pairs found
     */
    private static int countPairs(Map<Integer, Integer> counts) {
        int pairs = 0;
        for (int count : counts.values()) {
            if (count == 2) {
                pairs++;
            }
        }
        return pairs;
    }

    /**
     * Gets a description of the scoring combination.
     * @param diceValues Array of dice values
     * @return Human-readable description of the score
     */
    public static String getScoreDescription(int[] diceValues) {
        int score = calculateScore(diceValues);

        if (score == 5000) return "🎉 Five of a Kind!";
        if (score == 2000) return "⭐ Four of a Kind!";
        if (score == 1500) return "🎲 Straight!";
        if (score == 1000) return "🔥 Three of a Kind!";
        if (score == 750) return "🏠 Full House!";
        if (score == 500) return "👥 Two Pairs!";
        if (score > 0) return "✨ Points scored!";

        return "❌ No score";
    }

    /**
     * Checks if any scoring combination exists.
     * @param diceValues Array of dice values
     * @return true if score > 0, false otherwise
     */
    public static boolean hasScore(int[] diceValues) {
        return calculateScore(diceValues) > 0;
    }
}
