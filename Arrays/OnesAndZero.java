package Arrays;

public class OnesAndZero {
    static  int[] zerosandones(int[] arr){
        int zCount = 0;
        int oCount = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==0) {
                oCount++;
            }
            else{
                zCount++;
            }
        }
        int[] ans = {zCount,oCount};
        return  ans;
    }
    public static void main(String[] args) {
        int[] arr = {1,0,1,1,0,0,0,1,1,0,0,0,1};
        int[] ans = zerosandones(arr);
        System.out.println("count of zero "+ ans[0]);
        System.out.println("Count of one " +ans[1]);
    }
}
