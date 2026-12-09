package HashMap;
//write a programme to count frequency of elements in array
// Array elements are 1,2,2,3,3

import java.util.*;

public class FrequencyinArray {
    void main(){
        int[] arr={1,2,2,3,3};
        Map<Integer,Integer> map=new HashMap<>();
        for(int i:arr){
            map.put(i,map.getOrDefault(i, 0) + 1);
        }
        System.out.println(map);
    }
}
