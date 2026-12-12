package BinarySearch;

public class SqureRoot {

    public static void main(String[] args) {
        int n = 56;
        int e =n;
        int s = 0;
        int ans = -1;
        while (s<=n) {
            int mid = s+(e-s)/2;
            if (mid*mid<=n) {
                ans =mid;
                System.out.println(mid);
                 s=mid+1;
        }
        else{
            e=mid-1;
        }
    }
}
}
