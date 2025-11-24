package com.dicegame.utils;

import java.awt.*;

/**
 * Provides color schemes for the UI.
 * Supports light and dark themes.
 */
public class ColorScheme {

    // Dark Theme (Default)
    public static class Dark {
        public static final Color BACKGROUND = new Color(13, 17, 23);
        public static final Color SURFACE = new Color(22, 27, 34);
        public static final Color SURFACE_HOVER = new Color(30, 36, 44);
        public static final Color BORDER = new Color(48, 54, 61);
        public static final Color TEXT = new Color(201, 209, 217);
        public static final Color TEXT_SECONDARY = new Color(139, 148, 158);
        public static final Color ACCENT = new Color(88, 166, 255);
        public static final Color SUCCESS = new Color(63, 185, 80);
        public static final Color WARNING = new Color(210, 153, 34);
        public static final Color ERROR = new Color(255, 84, 89);
    }

    // Light Theme
    public static class Light {
        public static final Color BACKGROUND = new Color(255, 255, 255);
        public static final Color SURFACE = new Color(246, 248, 250);
        public static final Color SURFACE_HOVER = new Color(237, 241, 245);
        public static final Color BORDER = new Color(208, 215, 222);
        public static final Color TEXT = new Color(36, 41, 47);
        public static final Color TEXT_SECONDARY = new Color(87, 96, 106);
        public static final Color ACCENT = new Color(9, 105, 218);
        public static final Color SUCCESS = new Color(31, 136, 61);
        public static final Color WARNING = new Color(157, 106, 0);
        public static final Color ERROR = new Color(207, 34, 46);
    }

    /**
     * Gets the active color scheme (currently returns Dark theme).
     * @return Color scheme constants
     */
    public static Class<?> getActiveScheme() {
        return Dark.class; // Can be made configurable
    }
}
