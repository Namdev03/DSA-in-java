package strings;

public class consecutive {
    static int campress(char[] c) {
        int n = c.length;
        int i = 0;
        int writeIndex = 0;
        while (i < n) {
            char currentChar = c[i];
            int count = 0;
            // count the duplicate charechtor
            while (i < n && currentChar == c[i]) {
                i++;
                count++;
            }
            // insert into ans
            c[writeIndex] = currentChar;
            writeIndex++;
            // now insert the count
            if (count > 1) {
                String countstr = String.valueOf(count);
                for (char digit : countstr.toCharArray()) {
                    c[writeIndex] = digit;
                    writeIndex++;
                }
            }
        }

        return writeIndex - 1;
    }

    public static void main(String[] args) {
        char[] chars = { 'a', 'a', 'a', 'b', 'b', 'c', 'c', 'a', 'c', 'c', 'd', 'a' };
        System.out.println(campress(chars));
    }
}
