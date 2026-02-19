package ArrayDeque.task_1;

import java.util.ArrayDeque;
import java.util.Queue;

public class ArrayDequeExample {
    private Queue<Integer> queue;
    public ArrayDequeExample() {
        this.queue = new ArrayDeque<>();
    }
    public void addNumber(int number) {
        queue.add(number);
    }
    public void printNumber() {
        System.out.println(queue);
    }
}
