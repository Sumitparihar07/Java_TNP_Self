package DeQueue;

import java.util.PriorityQueue;

public class KDistance {
    void main(){
        int[] arr={6,5,3,2,8,10,9};
        int k=3;
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i=0;i<arr.length;i++) {
            pq.add(arr[i]);
            if(pq.size()>k) System.out.println(pq.poll()+ " ");
        }
        while(!pq.isEmpty()) System.out.println(pq.poll()+ " ");

    }
}
