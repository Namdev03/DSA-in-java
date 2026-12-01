package Arrays;

public class averageofelements {
    static double getAverage(int[] arg){
    double sum = 0;
    int n=arg.length;
     for(int i:arg){
        sum+=i;
     }
     double avrage = sum/n;
     return avrage;
     
    }
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60,71};
        System.out.println(getAverage(arr));
    }
}
