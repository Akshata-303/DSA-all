// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Scanner;

class Prime {
    public static void main(String[] args) {
        boolean isPrime;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter one number: ");
        int num = sc.nextInt();
        
        if (num < 2) isPrime = false;
        else isPrime = false;
        for (int i = 2; i<= num/i; i++){
            if((num % 2)== 0){
                isPrime = false;
                break;
            }
        }
        if (isPrime) System.out.println(num + " Prime number");
        else System.out.println(num + " not Prime number");
    }
}