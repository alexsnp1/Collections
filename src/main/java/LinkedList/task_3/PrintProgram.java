package LinkedList.task_3;

import java.util.Arrays;
import java.util.LinkedList;

public class PrintProgram {
    private LinkedList<String> list;
    public PrintProgram() {
        this.list = new LinkedList<>(Arrays.asList("first", "second", "third", "fourth", "fifth"));
    }
    public void addElement(String word) {
        list.add(word);
    }
    public void printFirstAndLastElements() {
        if (!list.isEmpty()) {
            System.out.println(list.getFirst());
            System.out.println(list.getLast());
        }
    }
}
