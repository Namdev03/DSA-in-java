package Recursion;

public class HouseRobbor {
    static int solve(int[] arr, int i) {
        if (i >= arr.length) {
            return 0;
        }
        // aik case hum solve karenge
        int include = arr[i] + solve(arr, i + 2);
        int exclude = 0 + solve(arr, i + 1);
        int finalAns = Math.max(include, exclude);
        return finalAns;
    }

    public static void main(String[] args) {
        int[] arr = { 2, 7, 9, 3, 1 };
        int i = 0;
        // int max = 0;
        int ans = solve(arr, i);
        System.out.println(ans);
    }
}