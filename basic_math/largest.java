package basic_math;

public class largest {
    public static int largestNumber(int[] a){
        int max = a[0];
        for(int i=1; i<a.length; i++){
            if(a[i] > max ){
                max = a[i];
            }

        }
        return max;
        
    }
    public static void main(String[] args){
        int a[] = {5, 23,123, 34,1,5,75};
        System.out.println(largestNumber(a));

    }
}
