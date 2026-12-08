
package BinarySearch;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class LowerBound {

    static int getLowerBound(int[] arr, int target) {
        int s = 0;
        int e = arr.length - 1;
        int ans = arr.length;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (arr[mid] >= target) {
                ans = mid;
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return ans;
    }

    static int getUpperBound(int[] arr, int target) {
        int s = 0;
        int e = arr.length - 1;
        int ans = arr.length;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (arr[mid] > target) {
                ans = mid;
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return ans;
    }

    static List<Integer> elementsOfOccurrence(int[] arr, int target) {

        int firstElement = getLowerBound(arr, target);
        int lastElement = getUpperBound(arr, target);

        List<Integer> list = new ArrayList<>();

        for (int i = firstElement; i < lastElement; i++) {
            list.add(arr[i]);
        }

        return list;
    }

    public static void main(String[] args) {

        int[] arr = {1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 5, 7, 9};

        int target = 5;

        System.out.println(elementsOfOccurrence(arr, target));
    }
}
