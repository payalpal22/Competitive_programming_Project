import java.util.*;
 
/**
 * Tic-Tac-Toe (DSA: 2D Array + Game State Checking)
 * ----------------------------------------------------
 * 2-player console game. Players alternate turns entering row & column.
 * Win/draw is checked after every move using row/column/diagonal scans.
 */
public class TicTacToe {
 
    static char[][] board = new char[3][3];
 
    static void initBoard() {
        for (int i = 0; i < 3; i++)
            Arrays.fill(board[i], '-');
    }
 
    static void printBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
 
    // returns true if 'player' has won
    static boolean checkWin(char player) {
        // rows & columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) return true;
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) return true;
        }
        // diagonals
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) return true;
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) return true;
        return false;
    }
 
    static boolean isBoardFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == '-') return false;
        return true;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        initBoard();
 
        char currentPlayer = 'X';
        boolean gameOver = false;
 
        System.out.println("========== TIC-TAC-TOE (2 Player) ==========");
        System.out.println("Enter row and column (0-2) to place your mark, e.g: 1 2");
        printBoard();
 
        while (!gameOver) {
            System.out.println("Player " + currentPlayer + "'s turn:");
            int row, col;
            try {
                System.out.print("Row (0-2): ");
                if (!sc.hasNextLine()) { System.out.println("No more input. Exiting."); break; }
                row = Integer.parseInt(sc.nextLine().trim());
                System.out.print("Col (0-2): ");
                if (!sc.hasNextLine()) { System.out.println("No more input. Exiting."); break; }
                col = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, please enter numbers 0-2.");
                continue;
            }
 
            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Out of bounds! Row and column must be 0, 1, or 2.");
                continue;
            }
            if (board[row][col] != '-') {
                System.out.println("Cell already occupied! Try again.");
                continue;
            }
 
            board[row][col] = currentPlayer;
            printBoard();
 
            if (checkWin(currentPlayer)) {
                System.out.println("🎉 Player " + currentPlayer + " WINS! 🎉");
                gameOver = true;
            } else if (isBoardFull()) {
                System.out.println("It's a DRAW!");
                gameOver = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
        sc.close();
    }
}