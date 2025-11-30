package Heap;

import java.util.PriorityQueue;

public class priorityQueue {
    public static void main(String[] args) {

        //Priority Queue by default is minHeap
        PriorityQueue minHeap=new PriorityQueue();
        minHeap.add(70);
        minHeap.add(10);
        minHeap.add(20);
        minHeap.add(30);
        minHeap.add(40);
        minHeap.add(5);
        System.out.println("the fteched element of minHeap is "+minHeap.peek());


        //Making priorityQueue maxHeap by using comparator

        //PriorityQueue does have overloaded constructors that accept a Comparator, but you must use generics when you use a Comparator in Java 8+.
        PriorityQueue<Integer> maxHeap=new PriorityQueue<Integer>((a, b) -> b-a);

//        Other options:
//        You override compare() ONLY when Java does NOT know how to compare your objects.
//                For simple types like Integer, String, you can use:
//        Option1:PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
//        Option2:
//        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(new Comparator<Integer>() {
//            @Override
//            public int compare(Integer a, Integer b) {
//                return b - a;  // descending
//            }
//        });

        maxHeap.add(70);
        maxHeap.add(10);
        maxHeap.add(20);
        maxHeap.add(3000);
        maxHeap.add(40);
        maxHeap.add(500);
        System.out.println("tHe fetched element of maxHeap is "+maxHeap.peek());

    }
}
