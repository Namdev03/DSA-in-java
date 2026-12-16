package strings;

public class Permutaion {

    static boolean compareFreq(int[] count, int[] count2) {

        for (int i = 0; i < 26; i++) {
            if (count[i] != count2[i]) {
                return false;
            }
        }
        return true;
    }

    static boolean checkInclusion(String s1, String s2) {

        if (s1.length() > s2.length()) {
            return false;
        }

        // Frequency table of s1
        int[] count = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            count[ch - 'a']++;
        }

        // First window frequency
        int windowLength = s1.length();
        int[] count2 = new int[26];

        for (int i = 0; i < windowLength; i++) {
            char ch = s2.charAt(i);
            count2[ch - 'a']++;
        }

        if (compareFreq(count, count2)) {
            return true;
        }

        // Sliding Window
        int i = windowLength;

        while (i < s2.length()) {

            // Add new character
            char newChar = s2.charAt(i);
            count2[newChar - 'a']++;

            // Remove old character
            char oldChar = s2.charAt(i - windowLength);
            count2[oldChar - 'a']--;

            if (compareFreq(count, count2)) {
                return true;
            }

            i++;
        }

        return false;
    }

    public static void main(String[] args) {

        String s1 = "ab";
        String s2 = "eidaboo";

        System.out.println(checkInclusion(s1, s2));
    }
}