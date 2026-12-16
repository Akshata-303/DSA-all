import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        int highest = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            if (arr[i] > highest) {
                highest = arr[i];
            }
        }

        // Hash table size = highest number + 1
        int[] hashTable = new int[highest + 1];

        // Store frequency
        for (int num : arr) {
            hashTable[num]++;
        }

        System.out.print("Enter number whose occurrence you want: ");
        int target = sc.nextInt();

        System.out.println("Occurrence of " + target + ": " + hashTable[target]);
    }
}