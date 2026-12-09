package HashMap;

import java.util.*;


public class leastFrequentElement {
    void main(){

        int[] arr={1,2,2,3,3,3};
        Map<Integer,Integer> map=new HashMap<>();
        for(int i:arr){
            map.put(i,map.getOrDefault(i, 0) + 1);
        }
        int ans = arr[0];
        for (int key : map.keySet()) {
            if (map.get(key) < map.get(ans)) {
                ans = key;
            }
        }

        System.out.println(ans);

    }
}
