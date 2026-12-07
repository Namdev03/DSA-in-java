package BinarySearch;

public class Binary {
    static  int binarySearch(int[] arr ,int target){
    int n = arr.length;
    int start=0;
    int end = n-1;
    while (start<=end) {
        int mid = start +(end-start)/2;
        if (arr[mid]==target) {
           return mid;
        }
        else if (arr[mid]>target) {
            end=mid-1;
        }
        else {
            start=mid+1;
        }
    }
    return -1;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,7,8,9,10};
        int target = 6;
        System.out.println( binarySearch(arr, target));
    }
}
