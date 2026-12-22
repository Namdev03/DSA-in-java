package Recursion;

public class JumpGame {
    
    static boolean solve(int[] arr,int index){
        if (index==arr.length-1) {
            return true;
        }
        if (index>=arr.length) {
            return  false;
        }
       if (arr[index]==0) {
        return false;
       }
       boolean recAns = false;
       int jumpValue = arr[index];
       for(int i=1;i<=jumpValue;i++){
        boolean ans = solve(arr, index+i);
        recAns = ans|| recAns;
        }
        return  recAns;

    }
    public static void main(String[] args) {
    int[] arr={1,1,1,2,4};
    int index =0;
    // int destination = arr.length-1;
    boolean ans  = solve(arr,index); 
    System.out.println(ans);
    }
}
