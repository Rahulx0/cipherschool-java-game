package com.dicegame.utils;

import java.awt.*;

/**
 * Application-wide constants for the Dice Game.
 * Centralizes configuration values.
 */
public class Constants {
    // Game Settings
    public static final int DEFAULT_TARGET_SCORE = 10000;
    public static final int MAX_ROLLS_PER_TURN = 3;
    public static final int MIN_PLAYERS = 2;
    public static final int MAX_PLAYERS = 6;

    // UI Dimensions
    public static final int WINDOW_WIDTH = 1000;
    public static final int WINDOW_HEIGHT = 700;
    public static final int DICE_SIZE = 80;
    public static final int DICE_SPACING = 15;

    // Colors
    public static final Color PRIMARY_COLOR = new Color(58, 166, 255);
    public static final Color SUCCESS_COLOR = new Color(63, 185, 80);
    public static final Color WARNING_COLOR = new Color(210, 153, 34);
    public static final Color DANGER_COLOR = new Color(255, 84, 89);
    public static final Color BACKGROUND_COLOR = new Color(13, 17, 23);
    public static final Color SURFACE_COLOR = new Color(22, 27, 34);
    public static final Color TEXT_COLOR = new Color(201, 209, 217);
    public static final Color BORDER_COLOR = new Color(48, 54, 61);

    // Fonts
    public static final String FONT_FAMILY = "Arial";
    public static final int FONT_SIZE_SMALL = 12;
    public static final int FONT_SIZE_MEDIUM = 14;
    public static final int FONT_SIZE_LARGE = 18;
    public static final int FONT_SIZE_TITLE = 24;

    // Application Info
    public static final String APP_NAME = "Multiplayer Dice Game";
    public static final String APP_VERSION = "1.0.0";
    public static final String APP_AUTHOR = "Your Name";
}
