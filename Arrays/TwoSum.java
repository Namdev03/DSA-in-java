package Arrays;

import java.util.Arrays;

public class TwoSum {

    static void twoSum(int[] arr, int target) {

        Arrays.sort(arr);

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            int sum = arr[left] + arr[right];

            if (sum == target) {

                System.out.println(
                    arr[left] + " + " + arr[right] + " = " + target
                );

                break;
            }
            else if (sum < target) {
                left++;
            }
            else {
                right--;
            }
        }
    }

    public static void main(String[] args) {

        int[] arr = {2, 4, 5, 6, 7, 2, 4, 5};

        int target = 11;

        twoSum(arr, target);
    }
}