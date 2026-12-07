package BinarySearch;

public class NumberOfOccurence {
    static int noOFoccurence(int[] arr ,int target){
        int n = arr.length;
        int start = 0;
        int end = n-1;
        int count = 0;
        while (start<=end) {
            int mid = start+(end-start)/2;
            if (arr[mid]==target) {
                count++;
            }
            else if (arr[mid]<target) {
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int[] arr = {1,3,3,3,3,4,5,6,7,8,9,10};
        int target  = 3;
        int ans = noOFoccurence(arr, target);
        System.out.println(ans);
    }
}
