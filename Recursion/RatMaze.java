package Recursion;
import java.util.*;

public class RatMaze {

    static void solve(int[][] maze, int row, int col,
                      String path, List<String> ans,
                      boolean[][] visited) {

        int n = maze.length;

        // Destination reached
        if (row == n - 1 && col == n - 1) {
            ans.add(path);
            return;
        }
        // Directions: Down, Left, Right, Up
        int[] dr = {1, 0, 0, -1};
        int[] dc = {0, -1, 1, 0};
        char[] dir = {'D', 'L', 'R', 'U'};

        for (int i = 0; i < 4; i++) {

            int newRow = row + dr[i];
            int newCol = col + dc[i];

            // Check boundaries, blocked cells and visited cells
            if (newRow >= 0 && newCol >= 0 &&
                newRow < n && newCol < n &&
                maze[newRow][newCol] == 1 &&
                !visited[newRow][newCol]) {

                // Choose
                visited[newRow][newCol] = true;

                // Explore
                solve(maze, newRow, newCol,
                      path + dir[i], ans, visited);

                // Backtrack: Undo choice
                visited[newRow][newCol] = false;
            }
        }
    }

    public static void main(String[] args) {

        int[][] maze = {
                {1, 0, 0, 0},
                {1, 1, 0, 1},
                {1, 1, 0, 0},
                {0, 1, 1, 1}
        };

        int n = maze.length;

        List<String> ans = new ArrayList<>();
        boolean[][] visited = new boolean[n][n];

        if (maze[0][0] == 1) {
            visited[0][0] = true;
            solve(maze, 0, 0, "", ans, visited);
        }

        System.out.println(ans);
    }
}