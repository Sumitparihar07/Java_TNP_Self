package HashMap;

import java.util.*;

public class ChangeElementOfHashMap {
    void main(){
        Map<Integer,String> map=new HashMap<>();
        map.put(1,"Java");
        map.put(2,"is");
        map.put(3,"Dynamic");
        System.out.println("Initial HashMap: "+ map);
        map.put(3,"Platform Independent");
        System.out.println("Updated HashMap: " + map);
    }
}
