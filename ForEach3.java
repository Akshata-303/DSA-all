import java.util.Arrays;

/*
Understanding the for-each loop:

for (int[] i : arr)

A 2D array is an array of 1D arrays.

arr contains:

[
    [1, 2, 3, 4],
    [2, 4, 6, 8],
    [3, 6, 9, 12]
]

Iteration 1:
i = [1, 2, 3, 4]

Iteration 2:
i = [2, 4, 6, 8]

Iteration 3:
i = [3, 6, 9, 12]

Here, i is an entire row (int[]), not a single integer.

Then,

for (int j : i)

iterates through each element of the current row.

For example, if:

i = [1, 2, 3, 4]

then:

j = 1
j = 2
j = 3
j = 4

Note:
System.out.println(i);

prints the array's reference (memory address), not its contents.

To print the elements, use:

System.out.println(Arrays.toString(i));
*/

public class ForEach3 {
    public static void main(String[] args) {
        int sum = 0;
        int arr[][] = new int[3][4];

        for (int i = 0; i<3; i++){
            for (int j = 0; j<4; j++){
                arr[i][j] = (i+1)*(j+1);
            }
        }
        
        System.out.println("elements of 2D array are: ");
        for (int i[]: arr){
            System.out.println("value of i is: " + i); //is an array object. Printing an array directly prints its reference (memory address), not its contents.
            System.out.println(Arrays.toString(i));
            for (int j: i){
                System.out.print(j + " ");
            }
            System.out.println();
        }

        for(int i[]: arr){
            for(int j: i){
                
                sum += j;
                System.out.println(j + " is value of array and sum is: " + sum);
            }
        }
        System.out.println("sum of all elements of 2D array is: " + sum);
    }
}
