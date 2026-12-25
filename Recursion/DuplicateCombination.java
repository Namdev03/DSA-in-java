package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DuplicateCombination {

    static void solve(int[] arr, int target, int index,
                      List<List<Integer>> list, List<Integer> output) {

        // Base case
        if (target == 0) {
            list.add(new ArrayList<>(output));
            return;
        }

        if (index >= arr.length || target < 0) {
            return;
        }

        // Include
        output.add(arr[index]);

        solve(arr, target - arr[index], index + 1, list, output);

        // Backtracking
        output.remove(output.size() - 1);

        // Exclude and skip duplicates
        while (index + 1 < arr.length && arr[index] == arr[index + 1]) {
            index++;
        }

        solve(arr, target, index + 1, list, output);
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 1, 4, 1, 5, 6, 7, 9};

        Arrays.sort(arr);

        int target = 15;

        List<List<Integer>> list = new ArrayList<>();
        List<Integer> output = new ArrayList<>();

        solve(arr, target, 0, list, output);

        System.out.println(list);
    }
}