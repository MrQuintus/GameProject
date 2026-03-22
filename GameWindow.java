/**
 * GameWindow.java
 * GUI for Number Trap using Java Swing with support for AI and 2-Player modes
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameWindow extends JFrame {
    // Color Scheme
    private final Color darkNavy = new Color(30, 58, 95);
    private final Color teal = new Color(45, 212, 191);
    private final Color lightBg = new Color(240, 249, 255);

    private GameLogic game;
    private String currentMode;
    private JLabel totalLabel;
    private JLabel messageLabel;
    private JLabel scoreLabel;
    private JLabel turnCountLabel;
    private JButton button1;
    private JButton button2;
    private JButton button3;
    private JButton passButton;
    private JButton newGameButton;
    private JButton resetScoresButton;
    private JButton changeModeButton;
    private JPanel gamePanel;
    private JLabel playerTurnLabel;
    private JLabel gameStatusLabel;
    private JPanel mainPanel;

    public GameWindow() {
        setTitle("Number Trap - Strategy Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 700);
        setLocationRelativeTo(null);
        setResizable(false);
        setLookAndFeel();

        showModeSelection();
    }

    private void setLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showModeSelection() {
        getContentPane().removeAll();

        JPanel selectionPanel = new JPanel(new BorderLayout(20, 20));
        selectionPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        selectionPanel.setBackground(lightBg);

        // Title
        JLabel titleLabel = new JLabel("⚔ Number Trap ⚔", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 40));
        titleLabel.setForeground(darkNavy);
        selectionPanel.add(titleLabel, BorderLayout.NORTH);

        // Mode Selection Panel
        JPanel modePanel = new JPanel(new GridLayout(2, 1, 20, 20));
        modePanel.setBackground(lightBg);
        modePanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        JLabel selectLabel = new JLabel("Select Game Mode:", SwingConstants.CENTER);
        selectLabel.setFont(new Font("Arial", Font.BOLD, 24));
        selectLabel.setForeground(darkNavy);
        modePanel.add(selectLabel);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 30, 0));
        buttonPanel.setBackground(lightBg);

        JButton aiButton = createModeButton("🤖 AI Mode", GameLogic.MODE_VS_AI);
        JButton playerButton = createModeButton("👥 2-Player Mode", GameLogic.MODE_VS_PLAYER);

        buttonPanel.add(aiButton);
        buttonPanel.add(playerButton);
        modePanel.add(buttonPanel);

        selectionPanel.add(modePanel, BorderLayout.CENTER);
        add(selectionPanel);
        setVisible(true);
    }

    private JButton createModeButton(String text, String mode) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 20));
        button.setBackground(teal);
        button.setForeground(darkNavy);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> {
            currentMode = mode;
            game = new GameLogic(21, mode);
            setupGameUI();
            updateDisplay();
        });

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(20, 184, 166));
                button.setFont(new Font("Arial", Font.BOLD, 22));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(teal);
                button.setFont(new Font("Arial", Font.BOLD, 20));
            }
        });

        return button;
    }

    private void setupGameUI() {
        getContentPane().removeAll();

        mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        mainPanel.setBackground(lightBg);

        // Title Panel
        JPanel titlePanel = new JPanel(new BorderLayout(10, 10));
        titlePanel.setBackground(darkNavy);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel titleLabel = new JLabel("⚔ Number Trap ⚔", SwingConstants.LEFT);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(teal);
        titlePanel.add(titleLabel, BorderLayout.WEST);

        String modeText = currentMode.equals(GameLogic.MODE_VS_AI) ? "VS AI" : "2 PLAYERS";
        JLabel modeLabel = new JLabel(modeText, SwingConstants.RIGHT);
        modeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        modeLabel.setForeground(new Color(200, 220, 240));
        titlePanel.add(modeLabel, BorderLayout.EAST);

        mainPanel.add(titlePanel, BorderLayout.NORTH);

        // Center panel - Game display with BorderLayout for better spacing
        gamePanel = new JPanel(new BorderLayout(0, 20));
        gamePanel.setBackground(lightBg);
        gamePanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // Current total display - Large and prominent (TOP)
        JPanel totalPanel = new JPanel(new BorderLayout());
        totalPanel.setBackground(lightBg);
        totalPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        totalLabel = new JLabel("Current Total: 0");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 56));
        totalLabel.setHorizontalAlignment(SwingConstants.CENTER);
        totalLabel.setForeground(teal);
        totalLabel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(teal, 4),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));
        totalLabel.setOpaque(true);
        totalLabel.setBackground(new Color(255, 255, 255));
        totalPanel.add(totalLabel, BorderLayout.CENTER);
        gamePanel.add(totalPanel, BorderLayout.NORTH);

        // Player turn indicator - LARGE in middle (CENTER)
        JPanel turnPanel = new JPanel(new BorderLayout());
        turnPanel.setBackground(lightBg);
        turnPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Turn counter and player indicator
        JPanel turnInfoPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        turnInfoPanel.setBackground(teal);
        turnInfoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(darkNavy, 3),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        turnCountLabel = new JLabel("Turn: 1");
        turnCountLabel.setFont(new Font("Arial", Font.BOLD, 28));
        turnCountLabel.setHorizontalAlignment(SwingConstants.CENTER);
        turnCountLabel.setForeground(darkNavy);
        turnInfoPanel.add(turnCountLabel);

        playerTurnLabel = new JLabel("Player 1's Turn!");
        playerTurnLabel.setFont(new Font("Arial", Font.BOLD, 40));
        playerTurnLabel.setHorizontalAlignment(SwingConstants.CENTER);
        playerTurnLabel.setForeground(darkNavy);
        turnInfoPanel.add(playerTurnLabel);

        turnPanel.add(turnInfoPanel, BorderLayout.CENTER);
        gamePanel.add(turnPanel, BorderLayout.CENTER);

        // Game info panel - Below the turn indicator (BOTTOM)
        JPanel infoPanel = new JPanel(new GridLayout(3, 1, 10, 15));
        infoPanel.setBackground(lightBg);
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        // Score display
        scoreLabel = new JLabel("Player 1: 0 | Player 2: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        scoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
        scoreLabel.setForeground(darkNavy);
        infoPanel.add(scoreLabel);

        // Game status/message
        gameStatusLabel = new JLabel("Add 1, 2, or 3 to reach 21 and you LOSE!");
        gameStatusLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        gameStatusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gameStatusLabel.setForeground(darkNavy);
        infoPanel.add(gameStatusLabel);

        messageLabel = new JLabel("");
        messageLabel.setFont(new Font("Arial", Font.ITALIC, 18));
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        messageLabel.setForeground(teal);
        infoPanel.add(messageLabel);

        gamePanel.add(infoPanel, BorderLayout.SOUTH);

        mainPanel.add(gamePanel, BorderLayout.CENTER);

        // Bottom panel - Buttons
        JPanel buttonPanel = new JPanel(new BorderLayout(15, 15));
        buttonPanel.setBackground(lightBg);

        // Action buttons (Add 1, 2, 3)
        JPanel actionPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        actionPanel.setBackground(lightBg);

        button1 = createGameButton("Add 1", 1);
        button2 = createGameButton("Add 2", 2);
        button3 = createGameButton("Add 3", 3);

        actionPanel.add(button1);
        actionPanel.add(button2);
        actionPanel.add(button3);

        buttonPanel.add(actionPanel, BorderLayout.CENTER);

        // Control buttons
        JPanel controlPanel = new JPanel(new GridLayout(2, 2, 15, 15));
        controlPanel.setBackground(lightBg);

        newGameButton = createControlButton("New Game");
        resetScoresButton = createControlButton("Reset Scores");
        changeModeButton = createControlButton("Change Mode");
        passButton = createControlButton("Pass Turn");

        controlPanel.add(newGameButton);
        controlPanel.add(resetScoresButton);
        controlPanel.add(changeModeButton);
        controlPanel.add(passButton);

        newGameButton.addActionListener(e -> startNewGame());
        resetScoresButton.addActionListener(e -> resetScores());
        changeModeButton.addActionListener(e -> showModeSelection());
        passButton.addActionListener(e -> passButtonPressed());

        // Hide pass button if AI mode
        passButton.setVisible(currentMode.equals(GameLogic.MODE_VS_PLAYER));

        buttonPanel.add(controlPanel, BorderLayout.SOUTH);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);
        revalidate();
        repaint();
    }

    private void passButtonPressed() {
        // In 2-player mode, pass the controller to the other player
        JOptionPane.showMessageDialog(this, 
            "Pass the controller to the next player!\n" + getNextPlayer() + " will go next.",
            "Pass Control",
            JOptionPane.INFORMATION_MESSAGE);
    }

    private String getNextPlayer() {
        return game.getCurrentPlayer().equals("PLAYER1") ? "Player 2" : "Player 1";
    }

    private JButton createGameButton(String text, int value) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 24));
        button.setPreferredSize(new Dimension(120, 80));
        button.setBackground(teal);
        button.setForeground(darkNavy);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> {
            handlePlayerMove(value);
        });

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(20, 184, 166));
                button.setFont(new Font("Arial", Font.BOLD, 26));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(teal);
                button.setFont(new Font("Arial", Font.BOLD, 24));
            }
        });

        return button;
    }

    private JButton createControlButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setPreferredSize(new Dimension(150, 70));
        button.setBackground(darkNavy);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(50, 80, 120));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(darkNavy);
            }
        });

        return button;
    }

    private void handlePlayerMove(int addition) {
        if (game.isGameOver()) {
            return;
        }

        game.playerMove(addition);
        updateDisplay();

        if (game.isGameOver()) {
            handleGameOver();
        } else if (currentMode.equals(GameLogic.MODE_VS_AI) && game.getCurrentPlayer().equals("AI")) {
            // AI's turn
            button1.setEnabled(false);
            button2.setEnabled(false);
            button3.setEnabled(false);
            passButton.setEnabled(false);

            SwingUtilities.invokeLater(() -> {
                try {
                    Thread.sleep(800);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                int aiMove = game.aiMove();
                updateDisplay();
                if (game.isGameOver()) {
                    handleGameOver();
                }
                button1.setEnabled(true);
                button2.setEnabled(true);
                button3.setEnabled(true);
                passButton.setEnabled(true);
            });
        }
    }

    private void handleGameOver() {
        String winner = game.getWinner();
        String winnerName = winner.equals("PLAYER1") ? "Player 1" : "Player 2";

        if (currentMode.equals(GameLogic.MODE_VS_AI)) {
            if (winner.equals("PLAYER1")) {
                gameStatusLabel.setText("🎉 YOU WIN! AI reached 21!");
                gameStatusLabel.setForeground(teal);
            } else {
                gameStatusLabel.setText("💀 YOU LOSE! You reached 21!");
                gameStatusLabel.setForeground(darkNavy);
            }
        } else {
            gameStatusLabel.setText("🎉 " + winnerName + " WINS! Opponent reached 21!");
            gameStatusLabel.setForeground(teal);
        }
        messageLabel.setText("Click 'New Game' to play again!");

        button1.setEnabled(false);
        button2.setEnabled(false);
        button3.setEnabled(false);
    }

    private void startNewGame() {
        game.resetGame();
        gameStatusLabel.setText("Add 1, 2, or 3 to reach 21 and you LOSE!");
        gameStatusLabel.setForeground(darkNavy);
        messageLabel.setText("");
        updateDisplay();
    }

    private void resetScores() {
        game.resetScores();
        startNewGame();
        gameStatusLabel.setText("Scores reset! New game started.");
        gameStatusLabel.setForeground(darkNavy);
    }

    private void updateDisplay() {
        totalLabel.setText("Current Total: " + game.getCurrentTotal());
        turnCountLabel.setText("Turn: " + game.getTurnCount());
        scoreLabel.setText("Player 1: " + game.getPlayer1Score() + " | Player 2: " + game.getPlayer2Score());

        if (game.isGameOver()) {
            button1.setEnabled(false);
            button2.setEnabled(false);
            button3.setEnabled(false);
            passButton.setEnabled(false);
        } else {
            if (currentMode.equals(GameLogic.MODE_VS_AI)) {
                button1.setEnabled(game.getCurrentPlayer().equals("PLAYER1"));
                button2.setEnabled(game.getCurrentPlayer().equals("PLAYER1"));
                button3.setEnabled(game.getCurrentPlayer().equals("PLAYER1"));
                passButton.setEnabled(false);

                if (game.getCurrentPlayer().equals("PLAYER1")) {
                    playerTurnLabel.setText("Your Turn!");
                    playerTurnLabel.setForeground(darkNavy);
                } else {
                    playerTurnLabel.setText("AI is thinking...");
                    playerTurnLabel.setForeground(darkNavy);
                }
            } else {
                // 2-Player mode
                button1.setEnabled(true);
                button2.setEnabled(true);
                button3.setEnabled(true);
                passButton.setEnabled(true);

                String playerName = game.getCurrentPlayer().equals("PLAYER1") ? "Player 1" : "Player 2";
                playerTurnLabel.setText(playerName + "'s Turn!");
                playerTurnLabel.setForeground(darkNavy);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameWindow());
    }
}

