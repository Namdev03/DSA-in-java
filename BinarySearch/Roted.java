package BinarySearch;

public class Roted {
    static int roted(int[] arr,int target){
        int n =arr.length;
        int s= 0;
        int e = n-1;
        int ans  = -1;
        while (s<=e) {
            int mid = s+(e-s)/2;
            //left wale ke liye
            if (arr[mid]==target) {
                return mid;
            }
            if (arr[s]<=arr[mid]) {
                if (arr[s]<=target && arr[mid]>=target) {
                    e= mid-1;
                }
                else{
                    s=mid+1;
                }
            }
            else{
                if (arr[e]>=target&&arr[mid]<=target) {
                   s=mid+1; 
                }
                else{
                    e=mid-1;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 4;
System.out.println(roted(nums, target));
    }
}
