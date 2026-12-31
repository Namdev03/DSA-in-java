
package Recursion;

import java.util.Arrays;

public class MergeSort {

    static void merge(int[] arr, int l, int r, int mid) {

        int leftArrLen = mid - l + 1;
        int rightArrLen = r - mid;

        int[] leftArr = new int[leftArrLen];
        int[] rightArr = new int[rightArrLen];

        // Copy left array
        for (int i = 0; i < leftArrLen; i++) {
            leftArr[i] = arr[l + i];
        }

        // Copy right array
        for (int i = 0; i < rightArrLen; i++) {
            rightArr[i] = arr[mid + 1 + i];
        }

        // Merge both arrays
        int i = 0;
        int j = 0;
        int m = l;

        while (i < leftArrLen && j < rightArrLen) {

            if (leftArr[i] <= rightArr[j]) {
                arr[m++] = leftArr[i++];
            } else {
                arr[m++] = rightArr[j++];
            }
        }

        // Copy remaining left elements
        while (i < leftArrLen) {
            arr[m++] = leftArr[i++];
        }

        // Copy remaining right elements
        while (j < rightArrLen) {
            arr[m++] = rightArr[j++];
        }
    }

    static void solve(int[] arr, int l, int r) {

        // Base condition
        if (l >= r) {
            return;
        }

        int mid = l + (r - l) / 2;

        // Divide
        solve(arr, l, mid);
        solve(arr, mid + 1, r);

        // Conquer (Merge)
        merge(arr, l, r, mid);
    }

    public static void main(String[] args) {

        int[] arr = {2, 4, 5, 7, 8, 6, 3};

        solve(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }
}
