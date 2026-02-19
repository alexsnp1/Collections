package HashSet.task_1;

import java.util.HashSet;
import java.util.Set;

public class HashSetExample {
    private Set<Integer> set;
    public HashSetExample() {
        this.set = new HashSet<>();
    }
    public void addNumber(Integer number) {
        set.add(number);
    }
    public void printSet() {
        System.out.println(set);
    }
}
