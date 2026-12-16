import java.util.*;


public class hashamp{
    public static void main(String[] args) {
        //key, value
        //ex: rollnumber is key and name is value
        //dynamic in nature
        //keys wont be in sorted order necessarly
        //time com: o(n)
        HashMap<Integer, String> hm = new HashMap<>();
        hm.put(2, "Shreeraksha");
        hm.put(1, "Akshata");
        hm.put(3, "Monica");
        System.out.println(hm);


    }
}