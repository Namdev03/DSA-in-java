package Recursion;

import java.util.ArrayList;
import java.util.List;

public class PhoneKeyBoard {
    static void solve(String digit,int index,String[] mapping, List<String> result, StringBuilder output){
       if (index>=digit.length()) {
           result.add(output.toString());
           return ;
       }
       int value = digit.charAt(index)-'0';
       String mappedString = mapping[value];
       for(int i =0;i<mappedString.length();i++){
        output.append(mappedString.charAt(i));
        solve(digit, index+1, mapping, result, output);
        output.deleteCharAt(output.length()-1);
        // solve(digit, index+1, mapping, result, output);
       }

    }
    public static void main(String[] args) {
        String[] mapping = { "", "", "abc", "def","ghi", "jkl", "mno","pqrs", "tuv", "wxyz"};
        String digit = "23";
        int index = 0;
        List<String> result = new  ArrayList<>();
        StringBuilder output = new StringBuilder();
        solve(digit,index,mapping,result,output);
        System.out.println(result);
    }
}
