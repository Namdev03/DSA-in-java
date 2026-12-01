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
    public int maximumNumber(int[] arr){
        int maxi = arr[0];
        for (int j = 0; j < arr.length; j++) {
            if (arr[j]>maxi) {
                maxi= arr[j];
            }
        }
        return maxi;
    }
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,70};
        searchelemnet s = new  searchelemnet();
        s.findElement(arr);
       int ans =  s.maximumNumber(arr);
       System.out.println("maximum no of array is "+ ans);
    }
}
