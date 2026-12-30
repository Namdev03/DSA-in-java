package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NQueen {

    static boolean isSafe(char[][] board, int n, int row, int col) {

        // Check left side of row
        for (int j = 0; j < col; j++) {
            if (board[row][j] == 'Q') {
                return false;
            }
        }

        // Check upper left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        // Check lower left diagonal
        for (int i = row + 1, j = col - 1; i < n && j >= 0; i++, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }

    static void solve(char[][] board, int n, int colIndex, List<List<String>> ans) {

        // Base case
        if (colIndex >= n) {
            List<String> temp = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                temp.add(new String(board[i]));
            }

            ans.add(temp);
            return;
        }

        // Try placing queen in every row of current column
        for (int row = 0; row < n; row++) {

            if (isSafe(board, n, row, colIndex)) {

                board[row][colIndex] = 'Q';

                solve(board, n, colIndex + 1, ans);

                // Backtracking
                board[row][colIndex] = '.';
            }
        }
    }

    public static void main(String[] args) {

        int n = 4;

        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        int colIndex = 0;

        List<List<String>> ans = new ArrayList<>();

        solve(board, n, colIndex, ans);

        System.out.println(ans);
    }
}