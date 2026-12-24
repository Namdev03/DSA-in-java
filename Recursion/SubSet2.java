package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubSet2 {

    static void solve(int[] arr, List<List<Integer>> output,
                      List<Integer> ans, int index) {

        if (index >= arr.length) {
            output.add(new ArrayList<>(ans));
            return;
        }

        // Include
        ans.add(arr[index]);
        solve(arr, output, ans, index + 1);

        // Backtracking
        ans.remove(ans.size() - 1);

        // Skip duplicates
        while (index + 1 < arr.length &&
               arr[index] == arr[index + 1]) {
            index++;
        }

        // Exclude
        solve(arr, output, ans, index + 1);
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 2};

        Arrays.sort(arr);

        List<Integer> ans = new ArrayList<>();
        List<List<Integer>> output = new ArrayList<>();

        solve(arr, output, ans, 0);

        System.out.println(output);
    }
}