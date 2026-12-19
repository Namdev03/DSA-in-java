package Recursion;

import java.util.Arrays;

public class Array {
    static void search(int[] arr, int target, int i) {
        int n = arr.length;
        if (i >= n) {
            System.out.println("target not found");
            return;
        }
        if (arr[i] == target) {
            System.out.println("Target found at " + i + " and this is target " + arr[i]);
            return;

        }

        search(arr, target, i + 1);

    }

    static int[] printArray(int[] arr, int i) {
        int n = arr.length;

        if (i >= n) {
            // System.out.println("program executed");
            return new int[n];
        }
        // System.out.println(arr[i]);
        int[] newArr = printArray(arr, i + 1);
        newArr[i] = arr[i];
        // System.out.println(arr[i]);
        return newArr;
    }

    static int maximumm(int[] arr, int maxi, int i) {
        int n = arr.length;
        if (i >= n) {
            return maxi;
        }
        if (arr[i] > maxi) {
            maxi = arr[i];
        }
        return maximumm(arr, maxi, i + 1);
    }
    static void digit(int d){
        if (d==0) {
            return ;
        }
        int di = d%10;
        System.out.println(di);
        d= d/10;
        digit(d);
    }
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 };
        int[] ans = printArray(arr, 0);
        System.out.println(Arrays.toString(ans));
        System.out.println(Arrays.toString(printArray(arr, 0)));
        System.out.println(maximumm(arr, arr[0], 0));
        int target = 0;
        search(arr, target, 0);
        digit(123);
    }
}
