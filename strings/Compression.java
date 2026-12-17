package strings;

import java.util.HashMap;
import java.util.Map;

public class Compression {
    static int compress(String[] s){
        int n= s.length;
        Map <String, Integer> m = new HashMap<>();
        for(String k:s){
            m.put(k,m.getOrDefault(k, 0)+1);
        }
        StringBuilder sb = new StringBuilder();
        for(Map.Entry<String,Integer> entry :m.entrySet()){
            sb.append(entry.getKey());
            sb.append(entry.getValue());
        }
        System.out.println(sb);
        int ans = sb.length();
        return  ans;
    }
    public static void main(String[] args) {
     String[] s = {"a","a","a","b","b","c","c","c","c","d"};
    System.out.println(compress(s));
    }
}
