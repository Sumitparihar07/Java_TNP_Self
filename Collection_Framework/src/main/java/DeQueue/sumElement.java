package DeQueue;

import java.util.*;

public class sumElement {
    void main(){
        int[] ropes={4,3,2,6};
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int r:ropes) pq.add(r);
        int cost=0;
        while(pq.size()>1){
            int first=pq.poll(),second=pq.poll();
            int sum=first+second;
            cost+=sum;
            pq.add(sum);
        }
        System.out.println("minimum cost: " + cost);
    }
}
