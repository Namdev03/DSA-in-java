
package strings;

public class RemoveAllOccurenceOfSubString {

    static String substring(String s, String part) {

        while (s.contains(part)) {

            int index = s.indexOf(part);

            s = s.substring(0, index)
                    + s.substring(index + part.length());
        }

        return s;
    }

    public static void main(String[] args) {

        String s = "abcabdabe";
        String part = "ab";

        System.out.println(substring(s, part));
    }
}
