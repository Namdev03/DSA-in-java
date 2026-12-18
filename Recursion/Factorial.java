package Recursion;

public class Factorial {
    static int fact(int n){
        if (n==0) {
            return 1;
        }
        int ans = n * fact(n-1);
        return ans;
    }
    public int powerOf(int n){
        if (n==0) {
            return 1;
        }
       int ans = 2*powerOf(n-1);
       return ans;
    }
    public static void main(String[] args) {
        int n = 5;
        Factorial f = new  Factorial();
        System.out.println("Factorial of 5 "+fact(n));
        System.out.println("power of 2 "+f.powerOf(6));
    }
}
