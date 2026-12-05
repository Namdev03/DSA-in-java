
package Arrays;

public class Pivot {

    static int[] pivot(int[] arr) {

        int n = arr.length;

        if (n == 0) {
            return new int[]{-1, -1};
        }

        int[] leftsum = new int[n];
        int[] rightSum = new int[n];

        leftsum[0] = arr[0];

        // Calculate prefix sum
        for (int i = 1; i < n; i++) {
            leftsum[i] = leftsum[i - 1] + arr[i];
        }

        rightSum[n - 1] = arr[n - 1];

        // Calculate suffix sum
        for (int i = n - 2; i >= 0; i--) {
            rightSum[i] = rightSum[i + 1] + arr[i];
        }

        // Find pivot index
        for (int k = 0; k < n; k++) {

            // int left = (k == 0) ? 0 : leftsum[k - 1];

            // int right = (k == n - 1) ? 0 : rightSum[k + 1];

            if (leftsum[k] == rightSum[k]) {
                return new int[]{k, arr[k]};
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {

        int[] arr = {1, 4, 6, 6, 5, 3, 3};

        int[] ans = pivot(arr);

        System.out.println(
            "Index of pivot Element: " + ans[0] +
            " and element is: " + ans[1]
        );
    }
}
