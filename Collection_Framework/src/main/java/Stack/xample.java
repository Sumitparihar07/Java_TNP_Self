package Stack;

import java.util.*;

public class xample {
    void main(){
        Stack<String> stack=new Stack<String>();
        stack.push("Ayush"); stack.push("Garvit");
        stack.push("Anit"); stack.push("Aman");
        stack.push("Garima");
        stack.pop();
        Iterator<String> itr = stack.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
}
