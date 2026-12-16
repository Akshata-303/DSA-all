package collections.List;
import java.util.*;

//Vector Class - Thread safe, overcome race condition
// according to industry Vector is used
public class vector {
    public static void main(String[] args){
        Vector<Integer> v = new Vector<>();
        v.add(10);
        v.add(20);
        v.add(30);
        v.add(40);
        v.add(50);
        System.out.println(v);
        System.out.println(v.size());
        System.out.println(v.get(1));
        System.out.println(v.remove(2));
        System.out.println(v);
        v.add(1, 15);
        System.out.println(v);
        System.out.println(v.contains(15));  
    }
    
}
