package strings;

import java.util.HashMap;
import java.util.Map;

public class RemoveAdjacentduplicateChar {
    static StringBuilder removeDuplicateString(String s){
        int n = s.length();
        Map<Character,Integer> m = new HashMap<>();
       for(int i=0;i<n;i++){
        char ch = s.charAt(i);
         m.put(ch,m.getOrDefault(ch,0)+1);
       }
       StringBuilder sb = new StringBuilder();
       for(Map.Entry<Character,Integer> entry:m.entrySet()){
        char key = entry.getKey();
        // System.out.println(key);
        int value = entry.getValue();
        if (	value % 2 != 0) {
            sb.append(key);
        }
       }
       return sb;
    }
    public static void main(String[] args) {
        String s = "aababceeeaa";
        System.out.println(removeDuplicateString(s));
    }
}
