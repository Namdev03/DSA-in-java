
package Arrays;

import java.util.ArrayList;
import java.util.List;

public class SubArray {

    static List<Integer> sumOfSubArray(int[] arr) {

        int n = arr.length;
        int currentSum = 0;
        int maxiSum = Integer.MIN_VALUE;

        int start = 0;
        int ansStart = 0;
        int ansEnd = 0;

        for (int i = 0; i < n; i++) {

            if (currentSum == 0) {
                start = i;
            }

            currentSum += arr[i];

            if (currentSum > maxiSum) {
                maxiSum = currentSum;
                ansStart = start;
                ansEnd = i;
            }

            if (currentSum < 0) {
                currentSum = 0;
            }
        }
        List<Integer> ansArray = new ArrayList<>();

        // Store maximum sum and indexes
        ansArray.add(maxiSum);
        ansArray.add(ansStart);
        ansArray.add(ansEnd);

        // Store actual subarray elements
        for (int i = ansStart; i <= ansEnd; i++) {
            ansArray.add(arr[i]);
        }

        return ansArray;
    }

    public static void main(String[] args) {

        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        List<Integer> ans = sumOfSubArray(arr);

        System.out.println("Maximum Sum: " + ans.get(0));

        System.out.println("Starting Index: " + ans.get(1));

        System.out.println("Ending Index: " + ans.get(2));

        System.out.println("Subarray: " + ans.subList(3, ans.size()));
    }
}
