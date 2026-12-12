package BinarySearch;

public class pivotElement {
    static int pivot(int[] arr){
        int n = arr.length;
        int s= 0;
        int e = n-1;
        int ans = -1;
        if (arr[s]<arr[e]) {
            return ans;
        }
        while (s<=e) {
            int mid = s+(e-s)/2;
            if (arr[mid]<arr[n-1]) {
            e = mid-1;
            }
            else{
                ans = mid;
                s=mid+1;
            }

        }
        return arr[ans];
        
    }
    public static void main(String[] args) {
        int[] arr ={4,5,6,1,2,3};
        System.out.println(pivot(arr));
    }
}
