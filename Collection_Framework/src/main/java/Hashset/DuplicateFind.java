package Hashset;

import java.util.*;

public class DuplicateFind {
    void main(){
        int[] arr={1,2,3,4,5};
        System.out.println(hasDuplicate(arr));
    }

    public static boolean hasDuplicate(int[] arr){
        Set<Integer> hashset=new HashSet<>();
        for(int num:arr){
            if(hashset.contains(num)){
                return true;
            }
            hashset.add(num);
        }
        return false;
    }
}
