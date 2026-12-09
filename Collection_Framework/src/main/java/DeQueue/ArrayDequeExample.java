package DeQueue;

import java.util.Collection;
import java.util.*;
import java.util.Iterator;

public class ArrayDequeExample {
    void main(){
        Deque<String> deque=new ArrayDeque<String>();
        deque.add("Ravi");
        deque.add("Vijay");
        deque.add("Ajay");

        for(String str:deque){
            System.out.println(str);
        }

    }
}
