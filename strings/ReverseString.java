package strings;

import java.util.Arrays;

public class ReverseString {
    public static void main(String[] args) {
        String s = "My Name is Namdev";
        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i > 0) {
                sb.append(" ");
            }
        }
        System.out.println("This is main String " + s);
        System.out.println("this is Array of Sting " + Arrays.toString(words));
        System.out.println("this is Reverse of String " + sb);
    }
}
