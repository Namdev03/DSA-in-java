package Recursion;

import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        String s = "My name is Namdev";
        String[] arrayofString = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i =arrayofString.length-1 ; i >=0 ; i--) {
          sb.append(arrayofString[i]).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}
