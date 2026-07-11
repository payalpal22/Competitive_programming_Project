import java.util.*;
 
/**
 * Sudoku Solver (DSA: Backtracking + Constraint Checking)
 * ---------------------------------------------------------
 * Step 1: Validate the GIVEN board -> checks rows, columns, and 3x3 boxes
 *         for duplicate numbers (0 = empty cell, ignored in validation).
 * Step 2: If structurally valid, solve it using backtracking and print
 *         the final solved board.
 */
public class SudokuSolver {
 
    static final int SIZE = 9;
 
    // ---------- STEP 1: VALIDATE GIVEN BOARD ----------
    static boolean isValidSudoku(int[][] board) {
        // check rows
        for (int r = 0; r < SIZE; r++) {
            boolean[] seen = new boolean[10];
            for (int c = 0; c < SIZE; c++) {
                int val = board[r][c];
                if (val == 0) continue;
                if (val < 1 || val > 9 || seen[val]) {
                    System.out.println("Invalid: duplicate/out-of-range value " + val + " in row " + r);
                    return false;
                }
                seen[val] = true;
            }
        }
        // check columns
        for (int c = 0; c < SIZE; c++) {
            boolean[] seen = new boolean[10];
            for (int r = 0; r < SIZE; r++) {
                int val = board[r][c];
                if (val == 0) continue;
                if (seen[val]) {
                    System.out.println("Invalid: duplicate value " + val + " in column " + c);
                    return false;
                }
                seen[val] = true;
            }
        }
        // check 3x3 boxes
        for (int boxRow = 0; boxRow < 3; boxRow++) {
            for (int boxCol = 0; boxCol < 3; boxCol++) {
                boolean[] seen = new boolean[10];
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        int val = board[boxRow * 3 + r][boxCol * 3 + c];
                        if (val == 0) continue;
                        if (seen[val]) {
                            System.out.println("Invalid: duplicate value " + val + " in 3x3 box (" + boxRow + "," + boxCol + ")");
                            return false;
                        }
                        seen[val] = true;
                    }
                }
            }
        }
        return true;
    }
 
    // ---------- STEP 2: SOLVE USING BACKTRACKING ----------
    static boolean isSafe(int[][] board, int row, int col, int val) {
        for (int i = 0; i < SIZE; i++) {
            if (board[row][i] == val) return false;          // row check
            if (board[i][col] == val) return false;          // column check
        }
        int boxRowStart = (row / 3) * 3;
        int boxColStart = (col / 3) * 3;
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (board[boxRowStart + r][boxColStart + c] == val) return false; // box check
        return true;
    }
 
    static boolean solveSudoku(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == 0) {
                    for (int val = 1; val <= 9; val++) {
                        if (isSafe(board, row, col, val)) {
                            board[row][col] = val;
                            if (solveSudoku(board)) return true;
                            board[row][col] = 0; // backtrack
                        }
                    }
                    return false; // no valid number fits -> trigger backtrack
                }
            }
        }
        return true; // all cells filled
    }
 
    static void printBoard(int[][] board) {
        for (int r = 0; r < SIZE; r++) {
            StringBuilder sb = new StringBuilder();
            for (int c = 0; c < SIZE; c++) {
                sb.append(board[r][c] == 0 ? "." : board[r][c]).append(" ");
                if ((c + 1) % 3 == 0 && c != 8) sb.append("| ");
            }
            System.out.println(sb.toString().trim());
            if ((r + 1) % 3 == 0 && r != 8) System.out.println("------+-------+------");
        }
    }
 
    // ---------- READ BOARD FROM USER ----------
    static int[][] readBoardFromUser(Scanner sc) {
        int[][] board = new int[SIZE][SIZE];
        System.out.println("Enter the Sudoku row by row.");
        System.out.println("Each row = 9 digits (0-9), space-separated. Use 0 for empty cells.");
        System.out.println("Example row: 5 3 0 0 7 0 0 0 0");
        System.out.println();
 
        for (int r = 0; r < SIZE; r++) {
            while (true) {
                System.out.print("Row " + r + ": ");
                String line = sc.nextLine().trim();
                String[] parts = line.split("\\s+");
                if (parts.length != SIZE) {
                    System.out.println("Please enter exactly 9 numbers separated by spaces. Try again.");
                    continue;
                }
                try {
                    int[] rowVals = new int[SIZE];
                    boolean ok = true;
                    for (int c = 0; c < SIZE; c++) {
                        int v = Integer.parseInt(parts[c]);
                        if (v < 0 || v > 9) { ok = false; break; }
                        rowVals[c] = v;
                    }
                    if (!ok) {
                        System.out.println("Values must be between 0 and 9. Try again.");
                        continue;
                    }
                    board[r] = rowVals;
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number found. Try again.");
                }
            }
        }
        return board;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.println("========== SUDOKU SOLVER ==========");
        int[][] board = readBoardFromUser(sc);
 
        System.out.println();
        System.out.println("========== STEP 1: VALIDATE GIVEN BOARD ==========");
        System.out.println("Your Sudoku:");
        printBoard(board);
 
        boolean valid = isValidSudoku(board);
        System.out.println();
        System.out.println("Result: This board is " + (valid ? "VALID (no conflicts)" : "INVALID"));
 
        if (!valid) {
            System.out.println("Cannot solve an invalid board. Fix the conflicts and try again.");
            sc.close();
            return;
        }
 
        System.out.println();
        System.out.println("========== STEP 2: SOLVING (BACKTRACKING) ==========");
        long start = System.nanoTime();
        boolean solved = solveSudoku(board);
        long timeMs = (System.nanoTime() - start) / 1_000_000;
 
        if (solved) {
            System.out.println("Solved successfully in " + timeMs + " ms:");
            System.out.println();
            printBoard(board);
        } else {
            System.out.println("No solution exists for this board (it's valid so far, but unsolvable overall).");
        }
 
        sc.close();
    }
}
