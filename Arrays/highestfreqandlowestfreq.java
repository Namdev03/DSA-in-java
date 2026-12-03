package Arrays;

import java.util.HashMap;

public class highestfreqandlowestfreq {
    static int[] highAndLow(int[] arr){
        HashMap <Integer,Integer> freq = new HashMap<>();
        for(int num:arr){
            freq.put(num,freq.getOrDefault(num, 0)+1);
        };
        int highestfreq = Integer.MIN_VALUE;
        int highestNum = -1;
        for(int key:freq.keySet()){
            System.out.println(key +" "+ freq.get(key) );
            int currentKey = key;
            int currentFreq = freq.get(key);
            if (currentFreq>highestfreq) {
                highestfreq = currentFreq;
                highestNum = currentKey;
            }
        }
        int lowestfreq = Integer.MAX_VALUE;
        int lowestNum = -1;
        for(int key:freq.keySet()){
            int cureentkey = key;
            int curentFreq = freq.get(key);
            if(curentFreq<lowestfreq){
                lowestfreq=curentFreq;
                lowestNum = cureentkey;
            }
        }
        int[] ans = {highestNum,lowestNum};
        return ans;

     }
    public static void main(String[] args) {
     int[] arr = {1,2,3,4,5,1,2,3,4,2,2,3,32,3,2,6,7,57,5,32,32,32,32,32,32};
     int[] ans = highAndLow(arr);
     System.out.println("highestNu "+ ans[0]+" LowestNum "+ans[1]);
        
    }
}
