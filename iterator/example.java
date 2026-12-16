package iterator;
import java.util.ArrayList;
import java.util.Iterator;

public class example {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println(list);

        Iterator<Integer> iterator = list.iterator(); // this points to ntg, means before 1
        while(iterator.hasNext()) {
            Integer num = iterator.next();
            System.out.println(num);
        }
    }
}
