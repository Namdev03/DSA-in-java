package Arrays;

import java.util.HashMap;

public class freq {
    static void getMode(int[] arr){
        HashMap <Integer,Integer> freq = new HashMap<>();
        for(int num:arr){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }
        for(int i:freq.keySet()){
            System.out.println(i+" "+ freq.get(i));
        }
    }
    public static void main(String[] args) {
        int[] arr = {10,3,2,4,3,5,3,5,4};
        getMode(arr);
    }
}

