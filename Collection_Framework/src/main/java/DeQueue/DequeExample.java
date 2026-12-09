package DeQueue;

import java.util.*;

public class DequeExample {
    void main(){
        Deque<String> deque=new ArrayDeque<String>();
        deque.offer("Arvind");
        deque.offer("Vimal");
        deque.add("Mukul");
        deque.offerFirst("Jai");
        System.out.println("String after Traversal: ");
        for(String s:deque){
            System.out.println(s);
        }
        deque.pollLast();
        System.out.println("Strings After Second traversal");
        for(String s:deque){
            System.out.println(s);
        }
    }
}
