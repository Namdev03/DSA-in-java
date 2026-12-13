
package BinarySearch;

public class BookAllocation {

    static boolean isValidAnswer(int[] arr, int k, int mid) {

        int students = 1;
        int pages = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > mid) {
                return false;
            }

            if (pages + arr[i] <= mid) {
                pages += arr[i];
            } else {
                students++;
                pages = arr[i];
            }
        }

        return students <= k;
    }

    public static void main(String[] args) {

        int[] arr = {20, 30, 40, 50, 60,70};
        int k = 2;

        int s = 0;
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            s = Math.max(s, arr[i]);
        }

        int e = sum;
        int ans = -1;

        while (s <= e) {

            int mid = s + (e - s) / 2;

            if (isValidAnswer(arr, k, mid)) {
                ans = mid;
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }

        System.out.println("Minimum maximum pages = " + ans);
    }
}
