package LinkedList.task_2;

import java.util.LinkedList;
import java.util.List;

public class TasksQueue {
    private LinkedList<String> linkedList;
    public TasksQueue() {
        this.linkedList = new LinkedList<>();
    }
    public void addTasks(String task) {
        linkedList.add(task);
    }
    public void processTask() {
        while (!linkedList.isEmpty()) {
        System.out.println(linkedList.poll());
    }

}
}
