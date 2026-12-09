package HashMap;

import java.util.*;

public class addElementsToHashMap {
    void main(){
        Map<Integer,String> map1=new HashMap<>();
        map1.put(1,"one");
        map1.put(2,"Two");
        map1.put(3,"Three");
        map1.put(4,"Four");
        Map<Integer,String> map2=new HashMap<>(map1);
        System.out.println("Mappings of HAshMap" +
                "map1 are:"+ map1);
        System.out.println("Mappings of HAshMap" +
                "map2 are:"+ map2);
    }
}
