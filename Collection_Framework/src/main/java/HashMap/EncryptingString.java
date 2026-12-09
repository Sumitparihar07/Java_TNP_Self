package HashMap;

import java.util.*;

public class EncryptingString {
    void main(){
        String s="Sumitparihar";
        char[] charArray=s.toCharArray();
        HashMap<Character, Integer> frequency = new HashMap<>();
        for (char c : charArray) {
            frequency.put(c, frequency.getOrDefault(c, 0) + 1);
        }

        System.out.println(frequency);


    }
}
