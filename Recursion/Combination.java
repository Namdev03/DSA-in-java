package Recursion;

import java.util.ArrayList;
import java.util.List;

public class Combination {

    static void solve(int[] arr, int k, List<List<Integer>> output,
                      List<Integer> ans, int index) {

        if (k == 0) {
            output.add(new ArrayList<>(ans));
            return;
        }

        if (index >= arr.length || k < 0) {
            return;
        }

        // Include: same index because repetition is allowed
        ans.add(arr[index]);
        solve(arr, k - arr[index], output, ans, index);

        // Backtracking
        ans.remove(ans.size() - 1);

        // Exclude: move to next index
        solve(arr, k, output, ans, index + 1);
    }

    public static void main(String[] args) {

        int[] arr = {2, 3, 6, 7};
        int k = 7;

        List<List<Integer>> output = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();

        solve(arr, k, output, ans, 0);

        System.out.println(output);
    }
}