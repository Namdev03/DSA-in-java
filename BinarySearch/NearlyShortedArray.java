package BinarySearch;

public class NearlyShortedArray {
    public static void main(String[] arg){
        int[] arr = {20,30,40,50};
        int n = 4;
        int s= 0;
       int e = n-1;
       int target = 40;
       while (s<=e) {
         int mid = s+(e-s)/2;
         if (arr[mid-1]==target) 
               System.out.println(mid-1);
          if (arr[mid]==target) 
            System.out.println(mid);
          
          if (arr[mid+1]==target) 
            System.out.println(mid+1);
           if (arr[mid]<target){
              s=mid+2;
           }
            else {
                e= mid-2;
            }
         }
    }
}
