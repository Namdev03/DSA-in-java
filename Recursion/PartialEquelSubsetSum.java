
package Recursion;

public class PartialEquelSubsetSum {

    static boolean solve(int[] arr, int target, int index) {

        if (target == 0) {
            return true;
        }

        if (target < 0) {
            return false;
        }

        if (index >= arr.length) {
            return false;
        }

        // Include
        boolean include = solve(arr, target - arr[index], index + 1);

        // Exclude
        boolean exclude = solve(arr, target, index + 1);

        return include || exclude;
        
    }

    public static void main(String[] args) {

        int[] arr = {1, 5, 11, 5};
        int sum = 0;

        for (int i : arr) {
            sum += i;
        }

        System.out.println(sum);

        if (sum % 2 != 0) {
            System.out.println(false);
            return;
        }

        int target = sum / 2;

        boolean ans = solve(arr, target, 0);

        System.out.println(ans);
    }
}
