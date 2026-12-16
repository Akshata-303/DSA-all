package basic_math;

public class reverse {
    public static int ReverseOfNumber(int n){
        int r = 0;
        int d;
        while(n != 0){
            d = n%10;
            r = (r * 10) + d;
            n = n/10;
        }
        return r;
    }

    public static boolean palindrom(int n){
        int rev;
        rev = ReverseOfNumber(n);
        return n == rev;
    }

    public static void main(String[] args){
        System.out.println(ReverseOfNumber(6783));
        System.out.println(palindrom(1421));
    }
    
}
