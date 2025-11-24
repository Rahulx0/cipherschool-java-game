package com.dicegame.views;

import com.dicegame.controllers.GameController;
import com.dicegame.models.*;
import com.dicegame.utils.Constants;
import javax.swing.*;
import java.awt.*;

/**
 * Main game panel containing dice display and controls.
 */
public class GamePanel extends JPanel {
    private GameController controller;
    private MainFrame mainFrame;
    private DicePanel dicePanel;
    private ControlPanel controlPanel;
    private JLabel currentPlayerLabel;
    private JLabel turnScoreLabel;

    public GamePanel(GameController controller, MainFrame mainFrame) {
        this.controller = controller;
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(15, 15));
        setBackground(Constants.BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeComponents();
    }

    private void initializeComponents() {
        // Top panel - Current player info
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Constants.SURFACE_COLOR);
        topPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Constants.BORDER_COLOR),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        currentPlayerLabel = new JLabel("Welcome! Start a new game", SwingConstants.CENTER);
        currentPlayerLabel.setFont(new Font(Constants.FONT_FAMILY, Font.BOLD, Constants.FONT_SIZE_TITLE));
        currentPlayerLabel.setForeground(Constants.PRIMARY_COLOR);

        turnScoreLabel = new JLabel("Turn Score: 0", SwingConstants.CENTER);
        turnScoreLabel.setFont(new Font(Constants.FONT_FAMILY, Font.PLAIN, Constants.FONT_SIZE_LARGE));
        turnScoreLabel.setForeground(Constants.TEXT_COLOR);

        topPanel.add(currentPlayerLabel, BorderLayout.NORTH);
        topPanel.add(turnScoreLabel, BorderLayout.SOUTH);

        // Center panel - Dice display
        dicePanel = new DicePanel(controller);

        // Bottom panel - Controls
        controlPanel = new ControlPanel(controller, mainFrame);

        add(topPanel, BorderLayout.NORTH);
        add(dicePanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
    }

    public void refresh() {
        if (controller.isGameActive()) {
            Player currentPlayer = controller.getCurrentPlayer();
            currentPlayerLabel.setText(currentPlayer.getName() + "'s Turn");

            int turnScore = ScoreCalculator.calculateScore(controller.getDiceSet().getValues());
            String description = ScoreCalculator.getScoreDescription(controller.getDiceSet().getValues());
            turnScoreLabel.setText("Turn Score: " + turnScore + " - " + description);
        } else {
            currentPlayerLabel.setText("Game Over!");
            turnScoreLabel.setText("Start a new game to play again");
        }

        dicePanel.refresh();
        controlPanel.refresh();
        revalidate();
        repaint();
    }
}
