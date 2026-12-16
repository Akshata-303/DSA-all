package custom_comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class descending {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(2);
        al.add(3);
        al.add(40);
        al.add(12);
        al.add(8);
        System.out.println(al);

        Collections.sort(al);
        System.out.println(al); // ascending order

        // Sort in descending order using an anonymous Comparator.
        Collections.sort(al, new Comparator<Integer>() {
            @Override
            public int compare(Integer num1, Integer num2) {
                if (num1 < num2) {
                    return 1;
                } else if (num1 > num2) {
                    return -1;
                }
                return 0;
            }
        });
        System.out.println(al);

        // Sorting in descending order using a lambda expression
        ArrayList<Integer> al2 = new ArrayList<>();
        al2.add(2);
        al2.add(3);
        al2.add(40);
        al2.add(12);
        al2.add(8);
        System.out.println(al2);

        Collections.sort(al2);
        System.out.println(al2); // ascending order

        // Sort in descending order using a lambda expression
        // num1 < num2 -> wrong order swap them return postive i.e 1
        // num1 < num2 -> right order

        Collections.sort(al2, (num1, num2) -> Integer.compare(num2, num1));
        System.out.println(al2);
    }
}
