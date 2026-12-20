package Recursion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Subsequence {

    static void getAllSubSequence(
            String s,
            int index,
            StringBuilder output,
            List<String> ans) {

        // Base case
        if (index >= s.length()) {
            ans.add(output.toString());
            return;
        }

        char ch = s.charAt(index);

        // Include
        output.append(ch);
        getAllSubSequence(s, index + 1, output, ans);

        // Exclude
        output.deleteCharAt(output.length() - 1);
        getAllSubSequence(s, index + 1, output, ans);
    }

    static List<String> powerSet(String s) {

        List<String> ans = new ArrayList<>();
        StringBuilder output = new StringBuilder();

        getAllSubSequence(s, 0, output, ans);

        Collections.sort(ans);

        return ans;
    }

    public static void main(String[] args) {

        String s = "abc";

        List<String> ans = powerSet(s);

        System.out.println(ans);
    }
}