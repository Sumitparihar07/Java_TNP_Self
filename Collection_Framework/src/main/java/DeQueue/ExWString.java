package DeQueue;

import java.util.PriorityQueue;

public class ExWString {
    void main(){
//        Use Collections.reverseOrder():

                PriorityQueue<Integer> pq=new PriorityQueue<>();
                pq.add(30); pq.add(10); pq.add(20);
                System.out.println(pq.peek());
                System.out.println(pq.poll());
                System.out.println(pq.poll());
                System.out.println(pq.poll());

    }
}
