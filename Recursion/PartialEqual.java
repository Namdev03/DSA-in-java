package Recursion;

import java.util.ArrayList;
import java.util.List;

public class PartialEqual {
    static boolean solve(int[] arr, int target, int index,List<Integer> output) {
        if (target == 0) {
            System.out.println(output);
            return true;
        }
        if (index>=arr.length||target<0) {
            return false;
        }
        //include
        output.add(arr[index]);
        if (solve(arr, target-arr[index], index+1, output)) {
            return  true;
        }
         //exclude
        output.remove(output.size()-1);
        return solve(arr, target, index+1, output);
       
    }

       static boolean answer() {
        int[] arr = { 1, 2, 11, 5 };
        int sum = 0;
        for (int i : arr) {
            sum += i;
        }
        if (sum%2==1) {
            return false;
        }
        int target = sum / 2;
        List<Integer> output = new ArrayList<>();
        int index = 0;
        boolean ans = solve(arr, target, index,output);
        // System.out.println(ans);
        // System.out.println(output);
        return  ans;
    }
    public static void main(String[] args) {
        System.out.println(answer());
    }
}
