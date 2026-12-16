package basic_math;


// time and space complexity of this program is O(log n) and O(1) respectively
public class count_digits {

    public static int countDigits(int num){
        int count = 0;
        if(num == 0){
            count = 1;
        }
        while(num != 0){
            num = num/10;
            count++;
        }
            return count;
    }
    public static void main(String[] args){
        int num = 2345678;

        System.out.println(countDigits(num));
    }
}
