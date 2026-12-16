package collections.Set;
//stores unique elements in random order, does not allow duplicates, and is implemented using a hash table. It provides constant time performance for basic operations like add, remove, and contains, assuming the hash function disperses the elements properly among the buckets. However, it does not guarantee any specific order of iteration over the elements.
//O(1) time performance for basic operations like add, remove, and contains, meaning that the time taken to perform these operations is constant and does not depend on the number of elements in the set. This is due to the underlying hash table structure, which allows for efficient searching and modification of elements. However, it is important to note that the actual performance may vary depending on factors such as the quality of the hash function and the load factor of the hash table.

import java.util.HashSet;

public class hashset {
    public static void main(String[]  args){

        HashSet<Integer> Hset =  new HashSet<>();
        Hset.add(1);
        Hset.add(4);
        Hset.add(2);
        Hset.add(2);
        Hset.add(9);
        System.out.println(Hset);
        Hset.remove(2);
        System.out.println(Hset);
        for(Integer num: Hset) {
            System.out.println(num);
        }
        //java does internal conversion
        for(var num: Hset) {
            System.out.println(num);
        }

    }
    
}
