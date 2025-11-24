package com.dicegame.views;

import com.dicegame.controllers.GameController;
import com.dicegame.models.Player;
import com.dicegame.utils.Constants;
import javax.swing.*;
import java.awt.*;

/**
 * Panel containing game control buttons.
 */
public class ControlPanel extends JPanel {
    private GameController controller;
    private MainFrame mainFrame;
    private JButton rollButton;
    private JButton endTurnButton;
    private JLabel rollsLabel;

    public ControlPanel(GameController controller, MainFrame mainFrame) {
        this.controller = controller;
        this.mainFrame = mainFrame;

        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15));
        setBackground(Constants.SURFACE_COLOR);
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Constants.BORDER_COLOR),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        initializeComponents();
    }

    private void initializeComponents() {
        // Rolls remaining label
        rollsLabel = new JLabel("Rolls Remaining: 3");
        rollsLabel.setFont(new Font(Constants.FONT_FAMILY, Font.BOLD, Constants.FONT_SIZE_MEDIUM));
        rollsLabel.setForeground(Constants.TEXT_COLOR);

        // Roll button
        rollButton = createStyledButton("🎲 Roll Dice", Constants.PRIMARY_COLOR);
        rollButton.addActionListener(e -> {
            if (controller.isGameActive()) {
                controller.rollDice();
                mainFrame.refreshUI();

                // Check if no more rolls left
                if (controller.getRollsRemaining() == 0) {
                    JOptionPane.showMessageDialog(this,
                        "No more rolls! End your turn.",
                        "Turn Complete",
                        JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        // End turn button
        endTurnButton = createStyledButton("✓ End Turn", Constants.SUCCESS_COLOR);
        endTurnButton.addActionListener(e -> {
            if (controller.isGameActive()) {
                controller.endTurn();
                mainFrame.refreshUI();

                // Check for winner
                if (!controller.isGameActive()) {
                    Player winner = controller.getCurrentPlayer();
                    JOptionPane.showMessageDialog(this,
                        "🎉 " + winner.getName() + " wins with " + winner.getScore() + " points!",
                        "Game Over",
                        JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        add(rollsLabel);
        add(rollButton);
        add(endTurnButton);
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font(Constants.FONT_FAMILY, Font.BOLD, Constants.FONT_SIZE_MEDIUM));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(150, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });

        return button;
    }

    public void refresh() {
        rollsLabel.setText("Rolls Remaining: " + controller.getRollsRemaining());
        rollButton.setEnabled(controller.isGameActive() && controller.getRollsRemaining() > 0);
        endTurnButton.setEnabled(controller.isGameActive() && controller.getRollsRemaining() < Constants.MAX_ROLLS_PER_TURN);
        revalidate();
        repaint();
    }
}
