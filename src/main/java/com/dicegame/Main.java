package com.dicegame;

import com.dicegame.views.MainFrame;
import javax.swing.*;

/**
 * Main entry point for the Multiplayer Dice Game application.
 * Demonstrates Java Swing GUI and OOP principles.
 * 
 * @author Your Name
 * @version 1.0
 */
public class Main {
    public static void main(String[] args) {
        // Run on Event Dispatch Thread for thread safety
        SwingUtilities.invokeLater(() -> {
            try {
                // Set system look and feel for native appearance
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                System.err.println("Could not set system look and feel: " + e.getMessage());
            }

            // Create and display the main game window
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
