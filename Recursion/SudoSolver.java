package Recursion;

public class SudoSolver {

    static boolean findEmptycel(char[][] board, int[] emptyCell) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    emptyCell[0] = i;
                    emptyCell[1] = j;
                    return true;
                }
            }
        }  
        return false;
    }

    static boolean isSafe(char[][] board, int row, int col, char ch) {

        // Check row and column
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == ch) {
                return false;
            }

            if (board[i][col] == ch) {
                return false;
            }
        }

        // Check 3x3 box
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;

        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (board[i][j] == ch) {
                    return false;
                }
            }
        }

        return true;
    }

    static boolean solve(char[][] board) {

        int[] emptyCell = new int[2];

        // Base case
        if (!findEmptycel(board, emptyCell)) {
            return true;
        }

        int rowIndex = emptyCell[0];
        int colIndex = emptyCell[1];

        for (int value = 1; value <= 9; value++) {

            char charValue = (char) (value + '0');

            if (isSafe(board, rowIndex, colIndex, charValue)) {

                board[rowIndex][colIndex] = charValue;

                if (solve(board)) {
                    return true;
                }

                // Backtracking
                board[rowIndex][colIndex] = '.';
            }
        }

        return false;
    }

    public static void main(String[] args) {

        char[][] board = {
                {'5','3','.','.','7','.','.','.','.'},
                {'6','.','.','1','9','5','.','.','.'},
                {'.','9','8','.','.','.','.','6','.'},
                {'8','.','.','.','6','.','.','.','3'},
                {'4','.','.','8','.','3','.','.','1'},
                {'7','.','.','.','2','.','.','.','6'},
                {'.','6','.','.','.','.','2','8','.'},
                {'.','.','.','4','1','9','.','.','5'},
                {'.','.','.','.','8','.','.','7','9'}
        };

        if (solve(board)) {
            for (char[] row : board) {
                System.out.println(row);
            }
        } else {
            System.out.println("No solution");
        }
    }
}