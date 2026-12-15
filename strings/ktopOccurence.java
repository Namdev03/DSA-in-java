package strings;

import java.util.HashMap;
import java.util.Map;

public class ktopOccurence {
    static int[] ktop(int[] arr, int k){
        int n =arr.length;
        Map<Integer,Integer> m = new HashMap<>();
      for (int a : arr) {
    m.put(a, m.getOrDefault(a, 0) + 1);
}
        int[] result = new int[k];
        int index = 0;
        for(int i=0;i<=k;i++){
            for(int num:m.keySet())
            result[index] = m.get(num);
        index++;
        }
        return result;
    }
    public static void main(String[] args) {
        int[] arr = {1,1,1,1,2,2,2,3,4,5,5,5};
        int k = 2;
      System.out.println(ktop(arr, k));
    }
}
