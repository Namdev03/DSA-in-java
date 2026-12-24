package Recursion;

import java.util.ArrayList;
import java.util.List;

public class Subset {
    static void solve (int[] arr, List<List<Integer>>  output,List<Integer> ans,int index){
     if (index>=arr.length) {
        output.add(new ArrayList<>(ans));
        // System.out.println(output);
        return ;
     }
     int currentValue = arr[index];
      ans.add(currentValue);
      solve(arr, output,ans, index+1);
     //backtracking
      ans.remove(ans.size()-1);
      solve(arr, output, ans,index+1);
    }
    public static void main(String[] args) {
        int[] arr ={1,2,3};
        List<Integer> ans = new ArrayList<>();
        List<List<Integer>>  output  =new ArrayList<>();
        int index =0;
        solve(arr,output,ans,index);
        System.out.println(output);
    }
}
