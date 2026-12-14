package strings;

public class Reverse {
    public static void main(String[] args) {
        String s = "My Name is Namdev";
        StringBuilder sb=new StringBuilder(); 
        for (int i = 0; i < s.length(); i++) {
          char ch = s.charAt(i);
          sb.append(ch);
         }
         System.out.println(sb);
    }
}
