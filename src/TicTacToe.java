import java.util.Scanner;

public class TicTacToe {
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static final String EMPTY = " ";
    private static final String[][] board = new String[ROWS][COLS];

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        do {
            // Reset the board, then alternate players until there is a win or tie.
            clearBoard();
            String player = "X";
            int moves = 0;
            boolean finished = false;
            while (!finished) {
                display();
                System.out.println("Player " + player + "'s turn.");
                int row;
                int column;
                // Convert the displayed positions to array indices and reject occupied cells.
                do {
                    row = SafeInput.getRangedInt(input, "Row", 1, ROWS) - 1;
                    column = SafeInput.getRangedInt(input, "Column", 1, COLS) - 1;
                    if (!isValidMove(row, column)) {
                        System.out.println("That spot is occupied. Try again.");
                    }
                } while (!isValidMove(row, column));
                board[row][column] = player;
                moves++;

                if (moves >= ROWS + COLS - 1 && isWin(player)) {
                    System.out.println("Player " + player + " wins!");
                    finished = true;
                } else if (moves >= ROWS + COLS && isTie()) {
                    System.out.println("It's a tie!");
                    finished = true;
                } else {
                    player = player.equals("X") ? "O" : "X";
                }
            }
            display();
        } while (SafeInput.getYNConfirm(input, "Play again?"));
    }

    private static void clearBoard() {
        for (int row = 0; row < ROWS; row++) {
            for (int column = 0; column < COLS; column++) {
                board[row][column] = EMPTY;
            }
        }
    }

    private static void display() {
        for (int row = 0; row < ROWS; row++) {
            System.out.print("|");
            for (int column = 0; column < COLS; column++) {
                System.out.print(" " + board[row][column] + " |");
            }
            System.out.println();
        }
    }

    private static boolean isValidMove(int row, int column) {
        return board[row][column].equals(EMPTY);
    }

    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagnalWin(player);
    }

    private static boolean isRowWin(String player) {
        for (int row = 0; row < ROWS; row++) {
            if (hasWinningLine(player, row, 0, 0, 1, COLS)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isColWin(String player) {
        for (int column = 0; column < COLS; column++) {
            if (hasWinningLine(player, 0, column, 1, 0, ROWS)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagnalWin(String player) {
        return hasWinningLine(player, 0, 0, 1, 1, ROWS)
                || hasWinningLine(player, 0, COLS - 1, 1, -1, ROWS);
    }

    private static boolean hasWinningLine(String player, int row, int column,
                                          int rowStep, int columnStep, int length) {
        for (int offset = 0; offset < length; offset++) {
            if (!board[row + offset * rowStep][column + offset * columnStep].equals(player)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isTie() {
        for (int row = 0; row < ROWS; row++) {
            if (!isBlocked(row, 0, 0, 1, COLS)) {
                return false;
            }
        }
        for (int column = 0; column < COLS; column++) {
            if (!isBlocked(0, column, 1, 0, ROWS)) {
                return false;
            }
        }
        return isBlocked(0, 0, 1, 1, ROWS) && isBlocked(0, COLS - 1, 1, -1, ROWS);
    }

    // A line cannot be won after it contains at least one mark from both players.
    private static boolean isBlocked(int row, int column, int rowStep, int columnStep, int length) {
        boolean hasX = false;
        boolean hasO = false;
        for (int offset = 0; offset < length; offset++) {
            String mark = board[row + offset * rowStep][column + offset * columnStep];
            hasX |= mark.equals("X");
            hasO |= mark.equals("O");
        }
        return hasX && hasO;
    }
}
