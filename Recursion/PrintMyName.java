package Recursion;

public class PrintMyName {
    static void print(int n) {
        if (n == 0) {
            System.out.println("program executed");
            return;
        }
        System.out.println("My Name is Namdav");
        print(n - 1);
    }

    static void print1ToN(int n,int count) {
        if (count>n) {
            return;
        }
        
         print1ToN(n, count+1);
         System.out.println(count);
    }

    public static void main(String[] args) {
        int n = 10;
        print(n);
        int count = 1;
        print1ToN(n,count);
    }
}
