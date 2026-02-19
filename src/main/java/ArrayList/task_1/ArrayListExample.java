package ArrayList.task_1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListExample {
    private List<Integer> list;
    public ArrayListExample() {
        this.list = new ArrayList<>(Arrays.asList(1,2,3,4,5));
    }
    public void addNumber(Integer number) {
        list.add(number);
    }
    public void printList() {
        System.out.println(list);
    }
}
