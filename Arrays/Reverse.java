package Arrays;

import java.util.Arrays;

public class Reverse {
    static void reverse(int[] arr){
        int n= arr.length;
        int start =0;
        int end = n-1;
        while (start<=end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
        for(int k:arr){
            System.out.println(k);
        }
    }
    public static void main(String[] args) {
        int[] arr = {10,304,56,20,78};
       reverse(arr);
    }
}
