package ArrayDeque.task_3;

import java.util.ArrayDeque;
import java.util.Deque;

public class Queue {
    Deque<Integer> deque;
    public Queue() {
        this.deque = new ArrayDeque<>();
    }
    public void addElementToTheTop(int number) {
        deque.addLast(number);
    }
    public void addElementToTheEnd(int number) {
        deque.addFirst(number);
    }
    public void printElements(){
        System.out.println(deque);
    }
    public void removeElementFromTheTop() {
        System.out.println(deque.pollFirst());
    }
    public void removeElementFromTheEnd() {
        System.out.println(deque.pollLast());
    }
}
