import java.util.*;

public class SudokuGenerator {
    public static Scanner sc = new Scanner(System.in);
    public static int[][] board = new int[9][9]; // user board
    public static int[][] solution = new int[9][9]; // solution board
    public static boolean[][] fixed = new boolean[9][9];
    
    public static void main(String[] args) {
        fillDiagonalBoxes();
        fillRemaining(0, 0);
        System.out.println("=== SOLVED BOARD ===");
        printBoard(board);

        copyBoard(board, solution);
        removeNumbers();
        markFixedClues();
        System.out.println("\n=== YOUR BOARD ===");
        printBoard(board);
        playSudoku();
    }
    
    // fill diagonals
    public static void fillDiagonalBoxes() {
        for (int i = 0; i < 9; i += 3) {
            fillBox(i, i);
        }
    }

    public static void fillBox(int row, int col) {
        int[] digits = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        shuffleArray(digits);

        int i = 0;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[row + r][col + c] = digits[i];
                i++;
            }
        }
    }

    public static void shuffleArray(int[] array) {
        for (int i = array.length - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }
    
    // fill the rest w/ recursion

    public static boolean fillRemaining(int row, int col) {
        if (col == 9) {
            row++;
            col = 0;
        }
        
        if (row == 9) return true;

        if (board[row][col] != 0) { 
            return fillRemaining(row, col + 1);
        }

        for (int digit = 1; digit <= 9; digit++) {
            if (check(row, col, digit)) {
                board[row][col] = digit;
                
                // recurses to fill the rest of the board
                if (fillRemaining(row, col + 1)) {
                    return true;
                }

                // backtracks if this digit caused "future" digits not to work
                board[row][col] = 0;
            }
        }
        // the digit did not work in the empty cell
        // allows backtracking to be called
        return false;
    }

    public static boolean check(int row, int col, int num) {
        for (int i = 0; i < board.length; i++) {
            if (board[row][i] == num || board[i][col] == num) return false;
        }

        int boxRowStart = row - row % 3;
        int boxColStart = col - col % 3;
    
        for (int i = boxRowStart; i < boxRowStart + 3; i++) {
            for (int j = boxColStart; j < boxColStart + 3; j++) {
                if (board[i][j] == num) return false;
            }
        }
        return true;
    }

    public static void printBoard(int[][] b) {
        String border = "+-------+-------+-------+";
        for (int row = 0; row < 9; row++) {
            if (row % 3 == 0) System.out.println(border);
            for (int col = 0; col < 9; col++) {
                if (col % 3 == 0) System.out.print("| ");
                System.out.print(b[row][col] == 0 ? "- " : b[row][col] + " ");
            }
            System.out.println("|");
        }
        System.out.println(border);
    }


    // part 2 extra credit
    public static void copyBoard(int[][] b1, int[][] b2) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                b2[r][c] = b1[r][c];
            }
        }
    }

    public static void playSudoku() {
        System.out.println("\nEnter your guesses in the form: row, col, num");
        System.out.println("Type 0 0 0 to quit.\n");

        while (true) {
            System.out.print("Your move: ");
            int row = sc.nextInt() - 1; 
            int col = sc.nextInt() - 1;
            int num = sc.nextInt();
            if (row == -1 && col == -1 && num == 0) {
                System.out.println("\nYou have quit. Here is the solution:");
                printBoard(solution);
                break;
            }

            if (row < 0 || row > 8 || col < 0 || col > 8 || num < 1 || num > 9) {
                System.out.println("Invalid input. Row and column must be 1-9, number must be 1-9. Try again.");
                continue;
            }

            if (fixed[row][col]) {
                System.out.println("You can't change a fixed clue. Try again.");
                continue;
            }

            if (solution[row][col] == num) {
                board[row][col] = num;
                System.out.println("Correct!\n");
                printBoard(board);
 
                if (isSolved()) {
                    System.out.println("Congratulations, you solved the puzzle!");
                    break;
                }
            } else {
                System.out.println("Wrong — try again.");
            }

        }
    }

    public static void removeNumbers() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (Math.random() > 0.8) board[i][j] = 0;
            }
        }
    }

    public static void markFixedClues() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                fixed[r][c] = (board[r][c] != 0);
            }
        }
    }

    public static boolean isSolved() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == 0) return false;
            }
        }
        return true;
    }
}