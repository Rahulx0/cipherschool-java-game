package com.dicegame.views;

import com.dicegame.controllers.GameController;
import com.dicegame.models.Dice;
import com.dicegame.utils.Constants;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Panel that displays and handles interaction with dice.
 */
public class DicePanel extends JPanel {
    private GameController controller;
    private DiceButton[] diceButtons;

    public DicePanel(GameController controller) {
        this.controller = controller;

        setLayout(new FlowLayout(FlowLayout.CENTER, Constants.DICE_SPACING, 20));
        setBackground(Constants.BACKGROUND_COLOR);

        diceButtons = new DiceButton[5];
        initializeDice();
    }

    private void initializeDice() {
        for (int i = 0; i < 5; i++) {
            final int index = i;
            diceButtons[i] = new DiceButton();
            diceButtons[i].addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (controller.isGameActive() && controller.getRollsRemaining() < Constants.MAX_ROLLS_PER_TURN) {
                        controller.toggleDiceHold(index);
                        refresh();
                    }
                }
            });
            add(diceButtons[i]);
        }
    }

    public void refresh() {
        if (controller.getDiceSet() != null) {
            for (int i = 0; i < 5; i++) {
                Dice die = controller.getDiceSet().getDice(i);
                if (die != null) {
                    diceButtons[i].setValue(die.getValue());
                    diceButtons[i].setHeld(die.isHeld());
                }
            }
        }
        revalidate();
        repaint();
    }

    /**
     * Custom button for displaying a die.
     */
    private class DiceButton extends JPanel {
        private int value = 1;
        private boolean held = false;

        public DiceButton() {
            setPreferredSize(new Dimension(Constants.DICE_SIZE, Constants.DICE_SIZE));
            setBackground(Constants.SURFACE_COLOR);
            setBorder(BorderFactory.createLineBorder(Constants.BORDER_COLOR, 2));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        public void setValue(int value) {
            this.value = value;
            repaint();
        }

        public void setHeld(boolean held) {
            this.held = held;
            if (held) {
                setBackground(Constants.SUCCESS_COLOR);
                setBorder(BorderFactory.createLineBorder(Constants.SUCCESS_COLOR, 3));
            } else {
                setBackground(Constants.SURFACE_COLOR);
                setBorder(BorderFactory.createLineBorder(Constants.BORDER_COLOR, 2));
            }
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int dotSize = 10;
            int spacing = 20;
            int centerX = getWidth() / 2;
            int centerY = getHeight() / 2;

            g2d.setColor(held ? Color.WHITE : Constants.TEXT_COLOR);

            // Draw dots based on value
            switch (value) {
                case 1:
                    drawDot(g2d, centerX, centerY, dotSize);
                    break;
                case 2:
                    drawDot(g2d, centerX - spacing, centerY - spacing, dotSize);
                    drawDot(g2d, centerX + spacing, centerY + spacing, dotSize);
                    break;
                case 3:
                    drawDot(g2d, centerX - spacing, centerY - spacing, dotSize);
                    drawDot(g2d, centerX, centerY, dotSize);
                    drawDot(g2d, centerX + spacing, centerY + spacing, dotSize);
                    break;
                case 4:
                    drawDot(g2d, centerX - spacing, centerY - spacing, dotSize);
                    drawDot(g2d, centerX + spacing, centerY - spacing, dotSize);
                    drawDot(g2d, centerX - spacing, centerY + spacing, dotSize);
                    drawDot(g2d, centerX + spacing, centerY + spacing, dotSize);
                    break;
                case 5:
                    drawDot(g2d, centerX - spacing, centerY - spacing, dotSize);
                    drawDot(g2d, centerX + spacing, centerY - spacing, dotSize);
                    drawDot(g2d, centerX, centerY, dotSize);
                    drawDot(g2d, centerX - spacing, centerY + spacing, dotSize);
                    drawDot(g2d, centerX + spacing, centerY + spacing, dotSize);
                    break;
                case 6:
                    drawDot(g2d, centerX - spacing, centerY - spacing, dotSize);
                    drawDot(g2d, centerX + spacing, centerY - spacing, dotSize);
                    drawDot(g2d, centerX - spacing, centerY, dotSize);
                    drawDot(g2d, centerX + spacing, centerY, dotSize);
                    drawDot(g2d, centerX - spacing, centerY + spacing, dotSize);
                    drawDot(g2d, centerX + spacing, centerY + spacing, dotSize);
                    break;
            }

            // Draw "HELD" text if held
            if (held) {
                g2d.setFont(new Font(Constants.FONT_FAMILY, Font.BOLD, 10));
                String heldText = "HELD";
                FontMetrics fm = g2d.getFontMetrics();
                int textWidth = fm.stringWidth(heldText);
                g2d.drawString(heldText, (getWidth() - textWidth) / 2, getHeight() - 8);
            }
        }

        private void drawDot(Graphics2D g2d, int x, int y, int size) {
            g2d.fillOval(x - size / 2, y - size / 2, size, size);
        }
    }
}
