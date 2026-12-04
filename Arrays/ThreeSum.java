
package Arrays;

import java.util.ArrayList;
import java.util.List;

public class ThreeSum {

    static List<List<Integer>> threeSum(int[] arr, int target) {

        List<List<Integer>> output = new ArrayList<>();

        int n = arr.length;

        for (int i = 0; i < n - 2; i++) {

            for (int j = i + 1; j < n - 1; j++) {

                for (int k = j + 1; k < n; k++) {

                    if (arr[i] + arr[j] + arr[k] == target) {

                        List<Integer> temp = new ArrayList<>();

                        temp.add(arr[i]);
                        temp.add(arr[j]);
                        temp.add(arr[k]);

                        output.add(temp);
                    }
                }
            }
        }

        return output;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};

        int target = 150;

        List<List<Integer>> ans = threeSum(arr, target);

        System.out.println(ans);
    }
}

