package TreeSet.task_1;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetExample {
    private Set<Integer> set;
    public TreeSetExample() {
        this.set = new TreeSet<>();
    }
    public void addNumber(Integer number) {
        set.add(number);
    }
    public void printSet() {
        for (Integer number : set)
            System.out.println(number);
    }
}
