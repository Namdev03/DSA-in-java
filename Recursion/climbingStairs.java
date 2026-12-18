package Recursion;

public class climbingStairs {
    static long cb(int n){
    if (n<=2) {
        return n;
    }
    long first =1;
    long secound = 2;
    for(int i=3;i<=n;i++){
        long thired = first+secound;
        first=secound;
        secound=thired;
    }
    return secound;
}

    public static void main(String[] args) {
        System.out.println(cb(50));
    }
}
