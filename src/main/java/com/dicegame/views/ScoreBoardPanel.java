package com.dicegame.views;

import com.dicegame.controllers.GameController;
import com.dicegame.models.Player;
import com.dicegame.utils.Constants;
import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Panel displaying all players' scores.
 */
public class ScoreBoardPanel extends JPanel {
    private GameController controller;
    private JPanel playersPanel;

    public ScoreBoardPanel(GameController controller) {
        this.controller = controller;

        setLayout(new BorderLayout(10, 10));
        setBackground(Constants.SURFACE_COLOR);
        setPreferredSize(new Dimension(250, 0));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Constants.BORDER_COLOR),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        initializeComponents();
    }

    private void initializeComponents() {
        // Title
        JLabel titleLabel = new JLabel("🏆 SCOREBOARD");
        titleLabel.setFont(new Font(Constants.FONT_FAMILY, Font.BOLD, Constants.FONT_SIZE_LARGE));
        titleLabel.setForeground(Constants.PRIMARY_COLOR);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Target score label
        JLabel targetLabel = new JLabel("Target: " + controller.getTargetScore());
        targetLabel.setFont(new Font(Constants.FONT_FAMILY, Font.PLAIN, Constants.FONT_SIZE_SMALL));
        targetLabel.setForeground(Constants.TEXT_COLOR);
        targetLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Constants.SURFACE_COLOR);
        headerPanel.add(titleLabel, BorderLayout.NORTH);
        headerPanel.add(targetLabel, BorderLayout.SOUTH);

        // Players panel
        playersPanel = new JPanel();
        playersPanel.setLayout(new BoxLayout(playersPanel, BoxLayout.Y_AXIS));
        playersPanel.setBackground(Constants.SURFACE_COLOR);

        JScrollPane scrollPane = new JScrollPane(playersPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    public void refresh() {
        playersPanel.removeAll();

        List<Player> players = controller.getPlayers();
        for (Player player : players) {
            JPanel playerCard = createPlayerCard(player);
            playersPanel.add(playerCard);
            playersPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        revalidate();
        repaint();
    }

    private JPanel createPlayerCard(Player player) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(5, 5));
        card.setMaximumSize(new Dimension(220, 80));
        card.setPreferredSize(new Dimension(220, 80));

        // Highlight active player
        if (player.isActive()) {
            card.setBackground(Constants.PRIMARY_COLOR.darker());
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Constants.PRIMARY_COLOR, 2),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
            ));
        } else {
            card.setBackground(Constants.BACKGROUND_COLOR);
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Constants.BORDER_COLOR),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
            ));
        }

        // Player name
        JLabel nameLabel = new JLabel(player.getName());
        nameLabel.setFont(new Font(Constants.FONT_FAMILY, Font.BOLD, Constants.FONT_SIZE_MEDIUM));
        nameLabel.setForeground(Constants.TEXT_COLOR);

        // Player score
        JLabel scoreLabel = new JLabel("Score: " + player.getScore());
        scoreLabel.setFont(new Font(Constants.FONT_FAMILY, Font.PLAIN, Constants.FONT_SIZE_LARGE));
        scoreLabel.setForeground(player.isActive() ? Constants.SUCCESS_COLOR : Constants.TEXT_COLOR);

        // Active indicator
        JLabel activeLabel = new JLabel(player.isActive() ? "⬤ ACTIVE" : "");
        activeLabel.setFont(new Font(Constants.FONT_FAMILY, Font.BOLD, Constants.FONT_SIZE_SMALL));
        activeLabel.setForeground(Constants.SUCCESS_COLOR);

        JPanel infoPanel = new JPanel(new GridLayout(3, 1));
        infoPanel.setOpaque(false);
        infoPanel.add(nameLabel);
        infoPanel.add(scoreLabel);
        infoPanel.add(activeLabel);

        card.add(infoPanel, BorderLayout.CENTER);

        return card;
    }
}
