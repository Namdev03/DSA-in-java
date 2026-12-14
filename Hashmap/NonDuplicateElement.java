
import java.util.HashMap;
import java.util.Map;

public class NonDuplicateElement {
    static int duplicate(int[] arr){
        Map<Integer,Integer> m= new HashMap<>();
        for(int k:arr){
            m.put(k,m.getOrDefault(k,0)+1);
        }
        int maxo=0;
        int ans = -1;
        int element = 0;
        for(int k:arr){
            // if (m.get(k)==1) {
            //     // System.out.println("only once occerance key is "+k);
            //     // return  k;
            // }
            if (m.get(k)>maxo) {
                maxo = m.get(k);
                ans = maxo;
                element = k;
            }
        }
       for(int k:m.keySet()){
        if (m.get(k)>1) {
            System.out.println("key "+k+" Frequency "+ m.get(k));
        }
       }
       System.out.println(ans);
        return  element;
    }
    public static void main(String[] args) {
        int[] arr = {50,50,50,1, 2, 7, 2, 4, 1, 5};

        System.out.println(duplicate(arr)); 
    }
}
