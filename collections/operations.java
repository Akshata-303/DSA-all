package collections;
import java.util.ArrayList;
import java.util.List;
import java.util.*;

//common algorithms for collections

public class operations {
    public static void main(String[] args){
        System.out.println("Collections");
        List<Integer> list = new ArrayList<>();
        list.add(20);
        list.add(5);
        list.add(30);
        System.out.println(list);
        Collections.sort(list); //sorts in ascending order
        System.out.println(list);

        System.out.println(Collections.max(list));
        System.out.println(Collections.min(list));
        System.out.println(Collections.frequency(list, 5)); //counts the frequency of 5 in list
        System.out.println(Collections.binarySearch(list, 30)); //searches for 30 in list and returns index of 30
        Collections.reverse(list); //reverses the order of elements in list
        System.out.println(list);

        int num = (int) Math.pow(2, 5); //2^5
        System.out.println(num);
    }
    
}
