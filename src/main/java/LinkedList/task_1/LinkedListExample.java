package LinkedList.task_1;

import java.util.LinkedList;
import java.util.List;

public class LinkedListExample {
    private List<String> list;
    public LinkedListExample() {
        this.list = new LinkedList<>();
    }
    public void addString(String word) {
        list.add(word);
    }
    public void printList() {
        System.out.println(list);
    }
}
