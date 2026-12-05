
package Arrays;

import java.util.ArrayList;
import java.util.List;

public class MissingElementwithduplicate {

    static List<Integer> findDisseperedNumbers(int[] arr) {

        List<Integer> result = new ArrayList<>();

        // Step 1: Marking
        for (int i = 0; i < arr.length; i++) {

            int index = Math.abs(arr[i]) - 1;

            if (arr[index] > 0) {
                arr[index] = -arr[index];
            }
        }

        // Step 2: Finding missing numbers
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 0) {
                result.add(i + 1);
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {4, 3, 2, 7, 8, 2, 3, 1};

        System.out.println(findDisseperedNumbers(arr));
    }
}
