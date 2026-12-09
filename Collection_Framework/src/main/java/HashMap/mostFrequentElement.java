package HashMap;

import java.util.HashMap;
import java.util.Map;

public class mostFrequentElement {
    void main(){

    int[] arr={1,2,2,3,3,3};
    Map<Integer,Integer> map=new HashMap<>();
        for(int i:arr){
        map.put(i,map.getOrDefault(i, 0) + 1);
    }
        int element = arr[0];
        for (int key : map.keySet()) {
            if (map.get(key) > map.get(element)) {
                element = key;
            }
        }
        System.out.println(element);
    }
}
