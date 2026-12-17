package Recursion;

public class PrintHellow {
    static void print(int n){
        if (n==0) {
            return ;
        }
        System.out.println("print hello");
        print(n-1);
    }
    public static void main(String[] args) {
        int n = 5;
        print(n);
    }
}
