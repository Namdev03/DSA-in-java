package Arrays;

import java.util.Arrays;

public class leftmove {
    static void leftMove(int[] arr){
        int n= arr.length;
        int first = arr[0];
        for(int i=0;i<=n-2;i++){
            arr[i]=arr[i+1];
        }
        arr[n-1]=first;
        System.out.println(Arrays.toString(arr));
    }
    public static void main(String[] args) {
        int[] arr = {1,3,5,6,7,8,9};
        leftMove(arr);
    }
}
