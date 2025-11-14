import java.util.Scanner;
import java.util.Arrays;

public class NQueensSolver {

    /**
     * Prints the chessboard to the console.
     * @param board The 2D array representing the board.
     * @param N The size of the board.
     */
    public static void printBoard(int[][] board, int N) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    /**
     * Checks if it's safe to place a queen at board[row][col].
     * This function only needs to check upwards as we place queens row by row.
     * @param board The current state of the board.
     * @param row The row to check.
     * @param col The column to check.
     * @param N The size of the board.
     * @return true if it's safe, false otherwise.
     */
    public static boolean isSafe(int[][] board, int row, int col, int N) {
        // Check for a queen in the same column (upwards)
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 1) {
                return false;
            }
        }

        // Check for a queen in the upper-left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }

        // Check for a queen in the upper-right diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < N; i--, j++) {
            if (board[i][j] == 1) {
                return false;
            }
        }

        return true;
    }

    /**
     * The main recursive backtracking function to solve the N-Queens problem.
     * @param board The chessboard.
     * @param row The current row to consider placing a queen in.
     * @param N The size of the board.
     * @return true if a solution is found, false otherwise.
     */
    public static boolean solveNQueens(int[][] board, int row, int N) {
        // Base case: If all queens have been placed successfully.
        if (row >= N) {
            return true;
        }

        // Check if a queen has already been pre-placed in this row.
        // If so, skip to the next row.
        boolean queenInRow = false;
        for (int c = 0; c < N; c++) {
            if (board[row][c] == 1) {
                queenInRow = true;
                break;
            }
        }
        if (queenInRow) {
            return solveNQueens(board, row + 1, N);
        }


        // Try placing a queen in each column of the current row.
        for (int col = 0; col < N; col++) {
            // Check if this position is safe
            if (isSafe(board, row, col, N)) {
                // Place the queen
                board[row][col] = 1;

                // Recur for the next row
                if (solveNQueens(board, row + 1, N)) {
                    return true;
                }

                // If placing queen in board[row][col] doesn't lead to a solution,
                // then backtrack and remove the queen from this position.
                board[row][col] = 0;
            }
        }

        // If a queen cannot be placed in any column of this row, return false.
        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter size of board (N): ");
        int N = scanner.nextInt();

        int[][] board = new int[N][N]; // Automatically initialized to 0

        System.out.print("Enter position of first queen (row and column, 0-based index): ");
        int firstRow = scanner.nextInt();
        int firstCol = scanner.nextInt();

        if (firstRow >= N || firstCol >= N || firstRow < 0 || firstCol < 0) {
            System.out.println("Invalid position!");
            scanner.close();
            return;
        }

        // Place the first queen on the board
        board[firstRow][firstCol] = 1;

        // Start the backtracking process from row 0
        if (solveNQueens(board, 0, N)) {
            System.out.println("\nN-Queens solution:");
            printBoard(board, N);
        } else {
            System.out.println("No solution exists with the first queen at the given position.");
        }

        scanner.close();
    }
}