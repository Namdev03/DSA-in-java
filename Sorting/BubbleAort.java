package Sorting;

import java.util.Arrays;

public class BubbleAort {
    static  void bubbleSort(int[] arr){
        int n= arr.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
             if (arr[j]>arr[j+1]) {
                int tem = arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=tem;
             }
             }
        }
    }
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 1, 2};

        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
