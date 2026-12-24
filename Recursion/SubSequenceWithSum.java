package Recursion;

import java.util.ArrayList;
import java.util.List;

public class SubSequenceWithSum {
    static boolean solve( int[] arr,int target, int sum,int index,List<Integer> list){
        if(sum ==target){
            System.out.println(list);
            return true;
        }
        if (index>=arr.length) {
            return false;
        }
        int currentElement = arr[index];
        list.add(currentElement);
        //include
         boolean include = solve(arr, target, sum+currentElement, index+1,list);
        //exclude
        list.remove(list.size()-1);
        boolean exclude =solve(arr, target, sum, index+1,list);
        return  include || exclude;
    }
    public static void main(String[] args) {
        int[] arr= {1,7,8,4,5,9};
        int index = 0;
        List<Integer> list = new ArrayList<>();
        int sum = 0;
        int target =15;
        boolean ans = solve(arr,target,sum,index,list);
        System.out.println(ans);
    }
}
