package Hashset;

import java.util.*;

public class UniqueCharacters {
    void main(){
        String s="Hello";
        Set<Character> set=new HashSet<>();
        for(char c: s.toCharArray()){
            set.add(c);
        }
        System.out.println(set.size());


    }
}
