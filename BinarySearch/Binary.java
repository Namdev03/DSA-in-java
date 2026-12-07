package BinarySearch;

public class Binary {
    static  void binarySearch(int[] arr ,int target){
    int n = arr.length;
    int start=0;
    int end = n-1;
    while (start<=end) {
        int mid = start +(end-start)/2;
        if (arr[mid]==target) {
            System.out.println("Target element is present in index "+ mid);
            break;
        }
        if (arr[mid]>target) {
            end--;
        }
          if (arr[mid]<target) {
            start++;
        }
    }
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int target = 6;
         binarySearch(arr, target);
    }
}
