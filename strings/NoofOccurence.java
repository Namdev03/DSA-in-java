package strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class NoofOccurence {
    public static void main(String[] args) {
        String s = "testsample";

        int n = s.length();

        char[] sa = new char[n];

        for (int i = 0; i < n; i++) {
            sa[i] = s.charAt(i);
        }
        System.out.println(Arrays.toString(sa));
        Map<Character,Integer> m = new HashMap<>();
        for (char k : sa) {
            m.put(k, m.getOrDefault(k, 0) + 1);
        }
        System.out.println(m);
        int noOfOcurence = -1;
       for(Map.Entry<Character,Integer>entry:m.entrySet()){
        if (noOfOcurence<entry.getValue()) {
            noOfOcurence= entry.getValue();
        }
       }
       System.out.println(noOfOcurence);
    }
}
