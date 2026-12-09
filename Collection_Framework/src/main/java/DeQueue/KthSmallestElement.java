package DeQueue;

import java.util.*;

public class KthSmallestElement {
    void main(){
        int[] arr={7,10,4,3,20,15};
        int k=4;
        PriorityQueue<Integer> maxHeap=new PriorityQueue<>(Collections.reverseOrder());
        for(int num:arr){
            maxHeap.add(num);
            if(maxHeap.size()>k){
                maxHeap.poll();
            }
        }
        System.out.println("Kth Smallest: "+ maxHeap.peek());

    }
}
