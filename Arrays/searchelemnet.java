package Arrays;

public class searchelemnet {
    public void findElement(int[] arr){
        int target = 40;
        int n = arr.length;
        boolean isExist = true;
        for (int i = 0; i < n; i++) {
            if (arr[i]==target) {
                System.out.println("Element is present at "+i);
                isExist = true;
                break;
            }
            else{
                isExist =false;
            }
        }
        if (isExist) {
            System.out.println("found");

        }
        else{
            System.out.println("not found");
        }
    }
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        searchelemnet s = new  searchelemnet();
        s.findElement(arr);
    }
}
