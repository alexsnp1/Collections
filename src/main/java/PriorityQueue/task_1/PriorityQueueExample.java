package PriorityQueue.task_1;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueExample {
    private Queue<Integer> priorityQueue;
    public PriorityQueueExample() {
        this.priorityQueue = new PriorityQueue<>();
    }
    public void addNumber(Integer number) {
        priorityQueue.add(number);
    }
    public void printPriorityQueue() {
        while (!priorityQueue.isEmpty()) {
            System.out.println(priorityQueue.poll());
        }
    }
}
