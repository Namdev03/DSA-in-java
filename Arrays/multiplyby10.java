
package Arrays;

import java.util.Arrays;

public class multiplyby10 {

    static int[] multiply(int[] arr) {

        int n = arr.length;
        int newArray[] = new int[n];

        for (int i = 0; i < n; i++) {

            int element = arr[i];
            int newElement = element * 10;

            newArray[i] = newElement;
        }

        return newArray;
    }

    public static void main(String[] args) {

        int[] arr = {10, 30, 40, 50, 60, 70};
        int[] ans = multiply(arr);
        for (int i : ans) {
            System.out.println(i);
        }
        System.out.println(Arrays.toString(multiply(arr)));
    }
}
