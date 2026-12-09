package DeQueue;

import java.util.*;

public class Demo {
    void main(){
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        pq.add(30); pq.add(10); pq.add(20);
        System.out.println(pq.peek());
        // 10 (smallest, only looks)
        System.out.println(pq.poll()); // 10 (remove it)
        System.out.println(pq.poll()); //20
        System.out.println(pq.poll()); //30
    }
}
