import java.util.*;
import java.util.LinkedList;
public class collns {
    public static void main(String[] args){
       PriorityQueue q = new PriorityQueue<>(5);

        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(4);
        q.offer(5);

        q.clear();
        System.out.println(q.poll());
        

        System.out.println(q);

    }
   
}        
