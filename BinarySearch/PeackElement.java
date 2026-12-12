package BinarySearch;

public class PeackElement {
    static  int peakElemen(int[] arr){
     int n = arr.length;
     int s=  0;
     int e=n-1;
    
     while (s<=e) {
        int mid = s+(e-s)/2;
        if (arr[mid]<arr[mid+1]) {
         s =mid+1;
       }
       else{
        e = mid-1;
       }
     }
     return  arr[s+1];
    }
    public static void main(String[] args) {
         int[] arr = {1, 3, 7, 5, 2};
         System.out.println(peakElemen(arr));
    }
}
