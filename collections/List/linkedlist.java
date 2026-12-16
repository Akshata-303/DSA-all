package collections.List;
import java.util.*;
//linkedlist is also dyncamid but 2 ended list, meaning that elements can be added or removed from both ends of the list (the head and the tail). It is implemented as a doubly-linked list, where each element (node) contains a reference to both the previous and next elements in the list. This allows for efficient insertion and deletion of elements at both ends of the list, but accessing elements in the middle of the list can be slower compared to ArrayList, as it requires traversing the list from the head or tail.

public class linkedlist {
    public static void main(String[] args){
        LinkedList<Integer> lList = new LinkedList<>();
        lList.add(10);
        lList.add(20);
        lList.add(30);
        lList.addFirst(1);
        lList.addLast(40);
        System.out.println(lList);
        System.out.println(lList.size());
        System.out.println(lList.get(1));
        lList.removeLast();
        lList.removeFirst();
        System.out.println(lList.remove(2));
        System.out.println(lList);
        lList.add(1, 15);
        System.out.println(lList);
        System.out.println(lList.contains(15));  
    }
    
}
