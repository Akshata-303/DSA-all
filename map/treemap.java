package map;
import java.util.HashMap;
import java.util.TreeMap;

public class treemap {
    public static void main(String[] args){
        TreeMap<Integer, String> hm =  new TreeMap<>();
        //stored always keys in sorted order
        //o(log(n))
        //dosen't store duplicate keys
        hm.put(2, "Shreeraksha");
        hm.put(1, "Akshata");
        hm.put(3, "Monica");
        hm.put(10, "Pragathi");
        hm.put(10, "Prema");
        hm.put(20, "Vidya");
        System.out.println(hm);
        System.out.println(hm.ceilingKey(9)); //give >= key value
        System.out.println(hm.floorKey(9)); //gives <= key value
        System.out.println(hm.keySet()); //gives all the keys
    }
}
