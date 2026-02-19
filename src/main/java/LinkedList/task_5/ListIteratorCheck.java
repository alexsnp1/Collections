package LinkedList.task_5;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorCheck {
    private List<Integer> list;

    public ListIteratorCheck() {
        this.list = new LinkedList<>();
    }

    public void addNumber(int number) {
        list.add(number);
    }
    public void checkListBothDirection() {
        ListIterator<Integer> it = list.listIterator();
        System.out.println("Forward: ");
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println("Backward: ");
        while (it.hasPrevious()) {
            System.out.println(it.previous());
        }
    }
}