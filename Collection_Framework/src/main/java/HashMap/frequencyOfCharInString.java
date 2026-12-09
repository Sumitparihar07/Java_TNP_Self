package HashMap;

import java.util.HashMap;

public class frequencyOfCharInString {
    void main(){
        String s="Java";

        HashMap<Character,Integer> map=new HashMap<>();
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c, 0) + 1);
        }
        System.out.println(map);

    }
}
