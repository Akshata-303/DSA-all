package collections.List;
import java.util.*;

//ArrayList is a resizable array implementation of the List interface. It allows for dynamic resizing, meaning that elements can be added or removed from the list without needing to specify a fixed size. ArrayList provides fast random access to elements and is generally more efficient for storing and accessing data compared to other List implementations like LinkedList. However, it may have slower performance for inserting or deleting elements in the middle of the list, as it requires shifting elements to maintain the order.
//its one ended list, meaning that elements can only be added or removed from one end of the list (the head). It is implemented as a doubly-linked list, where each element (node) contains a reference to both the previous and next elements in the list. This allows for efficient insertion and deletion of elements at both ends of the list, but accessing elements in the middle of the list can be slower compared to ArrayList, as it requires traversing the list from the head or tail.
public class arraylist {
    public static void main(String[] args){
        ArrayList<Integer> aList = new ArrayList<>();
        aList.add(10);
        aList.add(20);
        aList.add(30);
        System.out.println(aList);
        System.out.println(aList.size());
        System.out.println(aList.get(1));
        System.out.println(aList.remove(2));
        System.out.println(aList);
        aList.add(1, 15);
        System.out.println(aList);
        System.out.println(aList.contains(15));  

    }

}
