
import java.util.*;
 
/**
 * N-Queens Problem (DSA: Backtracking)
 * -------------------------------------
 * Part A: Validate a GIVEN board -> tells whether the current placement of
 *         queens is valid (no two queens attack each other).
 * Part B: Solve N-Queens from scratch -> prints every step (each queen
 *         placement / backtrack) and finally all valid solutions.
 */
public class NQueens {
 
    // ---------- PART A: VALIDATE A GIVEN BOARD ----------
    // board[i] = column index of the queen in row i, or -1 if no queen in that row
    static boolean isValidBoard(int[] board) {
        int n = board.length;
        for (int i = 0; i < n; i++) {
            if (board[i] == -1) continue; // empty row, skip
            for (int j = i + 1; j < n; j++) {
                if (board[j] == -1) continue;
                // same column
                if (board[i] == board[j]) return false;
                // same diagonal
                if (Math.abs(board[i] - board[j]) == Math.abs(i - j)) return false;
            }
        }
        return true;
    }
 
    static void printBoard(int[] board) {
        int n = board.length;
        for (int i = 0; i < n; i++) {
            StringBuilder row = new StringBuilder();
            for (int j = 0; j < n; j++) {
                row.append(board[i] == j ? "Q " : ". ");
            }
            System.out.println(row.toString().trim());
        }
    }
 
    // ---------- PART B: SOLVE N-QUEENS (BACKTRACKING) WITH STEPS ----------
    static int stepCount = 0;
    static List<int[]> allSolutions = new ArrayList<>();
 
    static boolean isSafe(int[] board, int row, int col) {
        for (int r = 0; r < row; r++) {
            int c = board[r];
            if (c == col || Math.abs(c - col) == Math.abs(r - row)) return false;
        }
        return true;
    }
 
    static void solve(int[] board, int row, int n) {
        if (row == n) {
            allSolutions.add(board.clone());
            System.out.println("\n>>> VALID SOLUTION #" + allSolutions.size() + " FOUND <<<");
            printBoard(board);
            return;
        }
        for (int col = 0; col < n; col++) {
            stepCount++;
            if (isSafe(board, row, col)) {
                board[row] = col;
                System.out.println("Step " + stepCount + ": Place queen at row " + row + ", col " + col + " -> OK, going deeper");
                solve(board, row + 1, n);
                System.out.println("Step " + stepCount + ": Backtrack from row " + row + ", col " + col);
                board[row] = -1;
            } else {
                System.out.println("Step " + stepCount + ": Try row " + row + ", col " + col + " -> INVALID (attacked), skip");
            }
        }
    }
 
    public static void main(String[] args) {
        System.out.println("========== PART A: VALIDATE A GIVEN BOARD ==========");
        // Example given board (4x4). board[i] = column of queen in row i.
        int[] givenBoard = {1, 3, 0, 2}; // a valid 4-queens placement
        System.out.println("Given board (row -> col): " + Arrays.toString(givenBoard));
        printBoard(givenBoard);
        boolean valid = isValidBoard(givenBoard);
        System.out.println("Result: This board is " + (valid ? "VALID ✅" : "INVALID ❌"));
 
        int[] invalidBoard = {0, 0, 1, 3}; // two queens share column 0
        System.out.println("\nGiven board (row -> col): " + Arrays.toString(invalidBoard));
        printBoard(invalidBoard);
        System.out.println("Result: This board is " + (isValidBoard(invalidBoard) ? "VALID ✅" : "INVALID ❌"));
 
        System.out.println("\n========== PART B: SOLVE N-QUEENS (SHOW ALL STEPS) ==========");
        int n = 4; // change n here (try 8 for the classic problem)
        int[] board = new int[n];
        Arrays.fill(board, -1);
        solve(board, 0, n);
 
        System.out.println("\n========== SUMMARY ==========");
        System.out.println("N = " + n);
        System.out.println("Total steps tried: " + stepCount);
        System.out.println("Total valid solutions found: " + allSolutions.size());
    }
}
 