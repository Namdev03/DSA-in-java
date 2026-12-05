package Arrays;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Duplicates {
    static void removeElement(int[] arr){
        Set <Integer> s = new HashSet<>();
        for(int num:arr){
            s.add(num);
        }
        System.out.println(s);
        System.out.println(s.size());
    }
   public static void main(String[] args) {
    int[] arr = {1,2,3,4,2,3,4,7,5,4};
    removeElement(arr);
   } 
}
