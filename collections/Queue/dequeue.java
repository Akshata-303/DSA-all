package collections.Queue;

import java.util.ArrayDeque;

//FIFO
//dequeue is 2 ended data structure

public class dequeue {
    public static void main(String[] args){
        ArrayDeque<Integer> de =  new ArrayDeque<>();
        de.offer(4); //add
        de.offer(1);
        de.offer(10);
        de.offer(54);
        de.offer(20);
        System.out.println(de);
        de.poll(); //take out 1st element
        System.out.println(de);
        System.out.println(de.peek()); //prints 1st element


    }
    
    
}
