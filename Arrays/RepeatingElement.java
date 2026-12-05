package Arrays;

import java.util.HashMap;
import java.util.Map;

public class RepeatingElement {
    static int repeatEl(int[] arr){
        Map<Integer,Integer> m=new HashMap<>();
        for(int i:arr){
            m.put(i,m.getOrDefault(i, 0)+1);
        }
        for(int keys:m.keySet()){
            System.out.println(m.get(keys));
            // if (m.get(keys)>1) {
            //     return keys;
            // }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {1,3,4,2,4,2,4,2,5,6};
        System.out.println(repeatEl(arr));
    }
}
