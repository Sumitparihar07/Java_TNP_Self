package DeQueue;

import java.util.*;

public class DequePalindrome {
    void main(){
        String str="madam";
        boolean bool=false;
        Deque<Character> deque=new ArrayDeque<>();
        for(char c: str.toCharArray()){
            deque.addFirst(c);
        }
        for (int i = 0; i < str.length(); i++) {
            if(!deque.isEmpty() && str.charAt(i)==deque.poll()){
                bool=true;

            } else {
                bool=false;
                break;
            }
        }
            System.out.println(bool);



    }
}
