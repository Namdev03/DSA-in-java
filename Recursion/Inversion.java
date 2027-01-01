package Recursion;

import java.util.ArrayList;
import java.util.List;

public class Inversion {
    public static void main(String[] args) {
        int[] arr= {2,4,1,3,5};
        List<List<Integer>> ans = new  ArrayList<>();
        
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    List<Integer> output = new ArrayList<>();
                    output.add(arr[i]);
                    output.add(arr[j]);
                    ans.add(output);
                    count++;
                }
            }
        }
        System.out.println(count);
        System.out.println(ans);
     }
}
