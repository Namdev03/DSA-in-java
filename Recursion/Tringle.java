
package Recursion;

import java.util.List;

public class Tringle {

    static int solve(List<List<Integer>> list, int rowindex, int colindex) {

        // Base case
        if (rowindex == list.size() - 1) {
            return list.get(rowindex).get(colindex);
        }

        // Recursive calls
        int down = solve(list, rowindex + 1, colindex);
        int diagonal = solve(list, rowindex + 1, colindex + 1);

        // Current element + minimum of both paths
        return list.get(rowindex).get(colindex)
                + Math.min(down, diagonal);
    }

    public static void main(String[] args) {

        List<List<Integer>> list = List.of(
                List.of(2),
                List.of(3, 4),
                List.of(6, 5, 7),
                List.of(4, 1, 8, 3)
        );

        int ans = solve(list, 0, 0);

        System.out.println(ans);
    }
}
