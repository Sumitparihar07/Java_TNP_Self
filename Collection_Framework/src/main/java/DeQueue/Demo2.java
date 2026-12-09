package DeQueue;

import java.util.PriorityQueue;

class student{
    int marks;
    String name;
    student(String name, int marks){
        this.name=name;
        this.marks=marks;
    }
}
public class Demo2 {
    void main(){
        PriorityQueue <student> pq=new PriorityQueue<>
                ((a,b)->b.marks-a.marks);
        pq.add(new student("Sumit",70));
        pq.add(new student("Aman",90));
        pq.add(new student("Neha",80));

        while(!pq.isEmpty()){
            student s=pq.poll();
            System.out.println(s.name+" "+ s.marks);

        }
    }
}
