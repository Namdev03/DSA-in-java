package Recursion;

import java.util.ArrayList;
import java.util.List;

public class SumOfSubSequence {
    static boolean solve(int[] arr,int target,int index, List<Integer> output){
       if (target==0) {
        System.out.println(output);
        return true;
       }
        
        output.add(arr[index]);
          if (solve(arr, target-arr[index], index+1,output)){
            return  true;
          };
        output.remove(output.size()-1);
        if (solve(arr, target, index+1,output)) {
            return  true;
        }
         return  false;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        List<Integer> output  = new  ArrayList<>();
        int target = 150;
        int index = 0;
        boolean ans = solve(arr,target,index,output);
        System.out.println(ans);
    }
}
