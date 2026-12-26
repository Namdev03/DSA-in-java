package Recursion;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import Collection.ArarrayList;


public class RatMaze0 {
    static boolean isSafeToMove( boolean[][] visited,int[][] maze,int newX, int newY,int n){
      if (newX<0||newX>=n||newY<0||newY>=n) {
        return false;
      }
      if (maze[newX][newY]==0) {
        return  false;
      }
      if (visited[newX][newY]==true) {
        return  false;
      }
      else
        return true;
    }
    static void solve(int[][] maze,int n, int scrX, int scrY, int desX, int desY, boolean[][] visited, List<String> ans,
            String path) {

        if (scrX == desX && scrY == desY) {
            ans.add(path);
        }
        visited[scrX][scrY] = true;
        int newX = scrX - 1;
        int newY = scrY;
        if (isSafeToMove(visited,maze,newX, newY,n)) {
            solve(maze,n, newX, newY, desX, desY, visited, ans, path + "U");
        }
        newX = scrX + 1;
        newY = scrY;
        if (isSafeToMove(visited,maze,newX, newY,n)) {
            solve(maze, n,newX, newY, desX, desY, visited, ans, path + "D");
        }
        newX = scrX;
        newY = scrY - 1;
        if (isSafeToMove(visited,maze,newX, newY,n)) {
            solve(maze,n, newX, newY, desX, desY, visited, ans, path + "L");
        }
        newX = scrX;
        newY = scrY + 1;
        if (isSafeToMove(visited,maze,newX, newY,n)) {
            solve(maze,n, newX, newY, desX, desY, visited, ans, path + "R");
        }
        //BackTrack
        visited[scrX][scrY]=false;
    }

    public static void main(String[] args) {
        int[][] maze = {
                { 1, 0, 0, 0 },
                { 1, 1, 0, 1 },
                { 1, 1, 0, 0 },
                { 0, 1, 1, 1 }
        };
        int n = maze.length;
        int scrX = 0;
        int scrY = 0;
        int desX = n - 1;
        int desY = n - 1;
        List<String> ans = new ArrayList<>();
        boolean[][] visited = new boolean[n][n];
        if (maze[0][0] == 0 || maze[n - 1][n - 1] == 0) {
            System.out.println(ans);
            return;
        }
        String path = "";
        solve(maze,n,scrX, scrY, desX, desY, visited, ans, path);
       Collections.sort(ans);
        System.out.println(ans);
    }
}
