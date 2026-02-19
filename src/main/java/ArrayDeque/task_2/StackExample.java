package ArrayDeque.task_2;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackExample {
    private Deque<Integer> stack;

    public StackExample() {
        this.stack = new ArrayDeque<>();
    }

    public void addNumber(Integer number) {
        stack.addLast(number);
    }

    public void printDeque() {
        while (!stack.isEmpty()) {
            System.out.println(stack.pollLast());
        }
    }
}
