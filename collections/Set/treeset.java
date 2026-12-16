package collections.Set;
import java.util.*;

public class treeset {
    public static void main(String[] args){
        //TreeSet Class - stores unique elements in sorted order, does not allow duplicates, and is implemented using a red-black tree. It provides log(n) time performance for basic operations like add, remove, and contains. The elements are ordered according to their natural ordering or by a specified comparator.
        //sorted order is confirmed, meaning that elements are stored in a sorted manner based on their natural ordering or a specified comparator. It does not allow duplicates, meaning that each element in the set must be unique. It is implemented using a red-black tree, which is a self-balancing binary search tree. This allows for efficient insertion, deletion, and lookup operations, with a time complexity of O(log n) for these operations.
        //log(n) time performance for basic operations like add, remove, and contains, meaning that the time taken to perform these operations grows logarithmically with the number of elements in the set. This is due to the underlying red-black tree structure, which ensures that the tree remains balanced and allows for efficient searching and modification of elements.
        TreeSet<Integer> Tset = new TreeSet<>();
        Tset.add(5);
        Tset.add(1);
        Tset.add(3);
        Tset.add(2);
        Tset.add(4);
        Tset.add(9);
        Tset.add(12);
        Tset.add(20);
        System.out.println(Tset);
        System.out.println(Tset.floor(11)); //prints near number <= than 11
        System.out.println(Tset.ceiling(11)); //prints near number >= than 11
        System.out.println(Tset.floor(9));
//        Tset.remove(3);
//        System.out.println(Tset);
//        for(Integer num: Tset) {
//            System.out.println(num);
//        }
    }
    
}
