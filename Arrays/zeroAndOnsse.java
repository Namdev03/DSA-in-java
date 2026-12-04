package Arrays;

import java.util.Arrays;

public class zeroAndOnsse {
    static int[] sortArray(int[] arr){
        int n = arr.length;
        int i =0; 
        int j= n-1;
        while (i<j) {
            if (arr[i]==1&&arr[j]==0) {
                int temp = arr[i];
                arr[i] =arr[j];
                arr[j]=temp;
            }
            else if (arr[i]==0) {
                i++;
            }
            else if (arr[j]==1) {
                j--;
            }
        }
        return  arr;
    }
    
    public static void main(String[] args) {
        int[] arr= {1,0,0,1,1,0,1};
        System.out.println(Arrays.toString(sortArray(arr)));
    }
}
