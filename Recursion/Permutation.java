package Recursion;

import java.util.ArrayList;
import java.util.List;

public class Permutation {

    static void solve(String str, int index, StringBuilder sb, List<String> ans) {

        // Base case
        if (index >= str.length()) {
            ans.add(sb.toString());
            return;
        }

        for (int i = 0; i < str.length(); i++) {

          //  Skip already used characters
            if (sb.indexOf(String.valueOf(str.charAt(i))) != -1) {
                continue;
            }
            // Include
            sb.append(str.charAt(i));

            solve(str, index + 1, sb, ans);

            // Backtracking
            sb.deleteCharAt(sb.length() - 1);
        }
    }
    public static void main(String[] args) {

        String str = "abc";
        int index = 0;

        StringBuilder sb = new StringBuilder();
        List<String> ans = new ArrayList<>();

        solve(str, index, sb, ans);

        System.out.println(ans);
    }
}