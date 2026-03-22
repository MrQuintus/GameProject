/**
 * GameLogic.java
 * Core game logic for Number Trap
 */
public class GameLogic {
    public static final String MODE_VS_AI = "VS_AI";
    public static final String MODE_VS_PLAYER = "VS_PLAYER";

    private int currentTotal;
    private int trapNumber;
    private String currentMode;
    private String currentPlayer;
    private boolean gameOverFlag;
    private String winner;
    private int player1Score;
    private int player2Score;
    private int turnCount;

    public GameLogic(int trapNumber, String mode) {
        this.currentTotal = 0;
        this.trapNumber = trapNumber;
        this.currentMode = mode;
        this.currentPlayer = "PLAYER1";
        this.gameOverFlag = false;
        this.winner = null;
        this.player1Score = 0;
        this.player2Score = 0;
        this.turnCount = 1;
    }

    /**
     * Player makes a move
     */
    public boolean playerMove(int addition) {
        if (gameOverFlag) {
            return false;
        }

        if (addition < 1 || addition > 3) {
            return false;
        }

        currentTotal += addition;

        if (currentTotal >= trapNumber) {
            gameOverFlag = true;
            winner = currentPlayer.equals("PLAYER1") ? "PLAYER2" : "PLAYER1";
            if (winner.equals("PLAYER1")) {
                player1Score++;
            } else {
                player2Score++;
            }
            return true;
        }

        // Switch player
        if (currentMode.equals(MODE_VS_PLAYER)) {
            currentPlayer = currentPlayer.equals("PLAYER1") ? "PLAYER2" : "PLAYER1";
        } else {
            currentPlayer = "AI";
        }
        turnCount++;

        return true;
    }

    /**
     * AI player makes a move
     */
    public int aiMove() {
        if (gameOverFlag) {
            return -1;
        }

        int move = calculateAIMove();
        currentTotal += move;

        if (currentTotal >= trapNumber) {
            gameOverFlag = true;
            winner = "PLAYER1";
            player1Score++;
        } else {
            currentPlayer = "PLAYER1";
        }

        return move;
    }

    /**
     * Calculate the best move for AI using simple strategy
     */
    private int calculateAIMove() {
        int remaining = trapNumber - currentTotal;

        // If we can win directly, do it
        if (remaining >= 1 && remaining <= 3) {
            return remaining;
        }

        // Try to leave opponent with a bad position
        int targetPosition = trapNumber - 3 - 1;

        if (currentTotal < targetPosition) {
            int optimalMove = targetPosition - currentTotal;
            if (optimalMove >= 1 && optimalMove <= 3) {
                return optimalMove;
            }
        }

        return Math.max(1, (currentTotal % 3) + 1);
    }

    /**
     * Reset game for new round
     */
    public void resetGame() {
        currentTotal = 0;
        currentPlayer = "PLAYER1";
        gameOverFlag = false;
        winner = null;
        turnCount = 1;
    }

    // Getters
    public int getCurrentTotal() {
        return currentTotal;
    }

    public int getTrapNumber() {
        return trapNumber;
    }

    public String getCurrentPlayer() {
        return currentPlayer;
    }

    public String getCurrentMode() {
        return currentMode;
    }

    public boolean isGameOver() {
        return gameOverFlag;
    }

    public String getWinner() {
        return winner;
    }

    public int getPlayer1Score() {
        return player1Score;
    }

    public int getPlayer2Score() {
        return player2Score;
    }

    public void resetScores() {
        player1Score = 0;
        player2Score = 0;
    }

    public int getTurnCount() {
        return turnCount;
    }

    // For backward compatibility with old score getters
    public int getHumanScore() {
        return player1Score;
    }

    public int getAIScore() {
        return player2Score;
    }
}
