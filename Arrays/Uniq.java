package Arrays;

public class Uniq {
    static int uniq(int[] arr){
        int u = 0;
        for(int num:arr){
             u ^=num;
        }
        return u;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,2,4,2,4,2};
System.out.println(uniq(arr));
    }
}
