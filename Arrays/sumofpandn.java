
package Arrays;

import java.util.Arrays;

public class sumofpandn {

    public int[] pAndNSum(int[] arr) {

        int positiveSum = 0;
        int negativeSum = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 0) {
                positiveSum += arr[i];
            } 
            else{
                negativeSum += arr[i];
            }
        }

        return new int[]{positiveSum, negativeSum};
    }

    public static void main(String[] args) {

        int[] arr = {-2, -5, -6, 40, -3, 50, 60, -70};

        sumofpandn s = new sumofpandn();

        int[] result = s.pAndNSum(arr);

        System.out.println("Positive Sum: " + result[0]);
        System.out.println("Negative Sum: " + result[1]);
    }
}
