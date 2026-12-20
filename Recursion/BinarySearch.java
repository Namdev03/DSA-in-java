package Recursion;

public class BinarySearch {

    static int search(int[] arr, int left, int right, int target) {

        // Base condition
        if (left > right) {
            return -1;
        }

        // Calculate mid
        int mid = left + (right - left) / 2;

        // Target found
        if (arr[mid] == target) {
            return mid;
        }

        // Search left half
        else if (arr[mid] > target) {
            return search(arr, left, mid - 1, target);
        }

        // Search right half
        else {
            return search(arr, mid + 1, right, target);
        }
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};

        int left = 0;
        int right = arr.length - 1;
        int target = 7;

        int result = search(arr, left, right, target);

        System.out.println("Target found at index: " + result);
    }
}