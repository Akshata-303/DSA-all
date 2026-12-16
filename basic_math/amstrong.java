package basic_math;

public class amstrong { 

    public static boolean isArmstrong(int n) {
        int original = n;
        int c=0;
        int d = 0;
        int temp = n;
         
        int count = 0;
        while(temp != 0){
            temp = temp/10;
            count++;
        }

        System.out.println("count of digits: "+count);

        while(n != 0){
            d = n%10;
            c = c + (int)Math.pow(d,count);
            n = n/10;
        }

        return (c==original);

    }



    public static void main(String[] args){
        int n = 153;
        System.out.println(isArmstrong(n));
    }



}
