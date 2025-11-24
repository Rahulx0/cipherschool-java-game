package com.dicegame.views;

import com.dicegame.controllers.GameController;
import com.dicegame.utils.Constants;
import javax.swing.*;
import java.awt.*;

/**
 * Main application window.
 * Creates and manages all UI panels.
 * Implements MVC pattern - View component.
 */
public class MainFrame extends JFrame {
    private GameController controller;
    private GamePanel gamePanel;
    private ScoreBoardPanel scoreBoardPanel;

    public MainFrame() {
        setTitle(Constants.APP_NAME);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        setLocationRelativeTo(null);
        setResizable(false);

        controller = new GameController();
        initializeComponents();

        // Show welcome screen on startup
        SwingUtilities.invokeLater(this::showWelcomeDialog);
    }

    private void initializeComponents() {
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Constants.BACKGROUND_COLOR);

        // Create menu bar
        createMenuBar();

        // Create main game panel
        gamePanel = new GamePanel(controller, this);

        // Create scoreboard panel
        scoreBoardPanel = new ScoreBoardPanel(controller);

        // Add panels to frame
        add(scoreBoardPanel, BorderLayout.WEST);
        add(gamePanel, BorderLayout.CENTER);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(Constants.SURFACE_COLOR);

        // Game menu
        JMenu gameMenu = new JMenu("Game");
        gameMenu.setForeground(Constants.TEXT_COLOR);

        JMenuItem newGameItem = new JMenuItem("New Game");
        JMenuItem settingsItem = new JMenuItem("Settings");
        JMenuItem exitItem = new JMenuItem("Exit");

        newGameItem.addActionListener(e -> startNewGame());
        settingsItem.addActionListener(e -> showSettings());
        exitItem.addActionListener(e -> System.exit(0));

        gameMenu.add(newGameItem);
        gameMenu.add(settingsItem);
        gameMenu.addSeparator();
        gameMenu.add(exitItem);

        // Help menu
        JMenu helpMenu = new JMenu("Help");
        helpMenu.setForeground(Constants.TEXT_COLOR);

        JMenuItem rulesItem = new JMenuItem("How to Play");
        JMenuItem aboutItem = new JMenuItem("About");

        rulesItem.addActionListener(e -> showRules());
        aboutItem.addActionListener(e -> showAbout());

        helpMenu.add(rulesItem);
        helpMenu.add(aboutItem);

        menuBar.add(gameMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private void showWelcomeDialog() {
        startNewGame();
    }

    public void startNewGame() {
        String[] options = {"2", "3", "4", "5", "6"};
        String choice = (String) JOptionPane.showInputDialog(
            this,
            "Select number of players:",
            "New Game Setup",
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[1]
        );

        if (choice != null) {
            int numPlayers = Integer.parseInt(choice);

            // Ask for player names
            for (int i = 0; i < numPlayers; i++) {
                String name = JOptionPane.showInputDialog(
                    this,
                    "Enter name for Player " + (i + 1) + ":",
                    "Player " + (i + 1)
                );
                if (name != null && !name.trim().isEmpty()) {
                    // Store name for later use
                }
            }

            controller.startNewGame(numPlayers);
            refreshUI();
        }
    }

    private void showSettings() {
        JDialog settingsDialog = new JDialog(this, "Settings", true);
        settingsDialog.setLayout(new BorderLayout(10, 10));
        settingsDialog.setSize(400, 200);
        settingsDialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(Constants.SURFACE_COLOR);

        JLabel targetLabel = new JLabel("Target Score:");
        targetLabel.setForeground(Constants.TEXT_COLOR);

        JTextField targetField = new JTextField(String.valueOf(controller.getTargetScore()));

        panel.add(targetLabel);
        panel.add(targetField);

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            try {
                int newTarget = Integer.parseInt(targetField.getText());
                controller.setTargetScore(newTarget);
                settingsDialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(settingsDialog, 
                    "Please enter a valid number", 
                    "Invalid Input", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });

        settingsDialog.add(panel, BorderLayout.CENTER);
        settingsDialog.add(saveButton, BorderLayout.SOUTH);
        settingsDialog.setVisible(true);
    }

    private void showRules() {
        String rules = "<html><body style='width: 400px; padding: 10px;'>" +
                "<h2>🎲 How to Play</h2>" +
                "<p><b>Objective:</b> Be the first player to reach " + controller.getTargetScore() + " points!</p>" +
                "<h3>Scoring:</h3>" +
                "<ul>" +
                "<li><b>Five of a Kind:</b> 5000 points</li>" +
                "<li><b>Four of a Kind:</b> 2000 points</li>" +
                "<li><b>Straight (1-2-3-4-5 or 2-3-4-5-6):</b> 1500 points</li>" +
                "<li><b>Three of a Kind:</b> 1000 points</li>" +
                "<li><b>Full House:</b> 750 points</li>" +
                "<li><b>Two Pairs:</b> 500 points</li>" +
                "<li><b>Each 1:</b> 100 points</li>" +
                "<li><b>Each 5:</b> 50 points</li>" +
                "</ul>" +
                "<p><b>Gameplay:</b> Roll dice, click to hold/unhold, and re-roll up to 3 times per turn.</p>" +
                "</body></html>";

        JOptionPane.showMessageDialog(this, 
            rules, 
            "Game Rules", 
            JOptionPane.INFORMATION_MESSAGE);
    }

    private void showAbout() {
        String about = "<html><body style='width: 300px; text-align: center;'>" +
                "<h2>" + Constants.APP_NAME + "</h2>" +
                "<p>Version " + Constants.APP_VERSION + "</p>" +
                "<p>A Java Swing multiplayer dice game</p>" +
                "<p>Demonstrating OOP principles</p>" +
                "<br>" +
                "<p>Created by: " + Constants.APP_AUTHOR + "</p>" +
                "</body></html>";

        JOptionPane.showMessageDialog(this, 
            about, 
            "About", 
            JOptionPane.INFORMATION_MESSAGE);
    }

    public void refreshUI() {
        gamePanel.refresh();
        scoreBoardPanel.refresh();
        revalidate();
        repaint();
    }
}
