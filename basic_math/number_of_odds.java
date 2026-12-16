package basic_math;

public class number_of_odds {
    public static int CountOdds(int n){
        int count = 0;
        int d;
        while(n != 0){
            d = n%10;
            if(d%2 == 1){
                count ++;
            }
            n = n/10;
        }
        return count;
    }

    public static void main(String[] args){
        int n = 3;
        System.out.println(CountOdds(n));

    }
    
    
}
