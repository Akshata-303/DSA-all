package collections.Queue;
import java.util.*;

//also called as min heap DS

public class priorityqueue {
    public static void main(String[] args){
        //stored elements
        //whenever ask peek gives smallest element
        //not in ascending order
        //peak gives smallest element
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.offer(8);
        pq.offer(3);
        pq.offer(15);
        pq.offer(2);
        pq.offer(1);
        pq.offer(17);
        System.out.println(pq);
        System.out.println(pq.peek());
        System.out.println(pq);
        pq.poll(); //removes 1st element
        System.out.println(pq);
        pq.poll();
        System.out.println(pq);
        System.out.println(pq.peek());
        System.out.println(pq);
        while(pq.isEmpty() == false){
            System.out.println(pq.peek()); //print 3 continuously as its smallest
            pq.poll(); //removes smallest numbers one by one

        }


    }

}
