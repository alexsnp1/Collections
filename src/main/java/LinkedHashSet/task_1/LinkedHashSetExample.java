package LinkedHashSet.task_1;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetExample {
    private Set<String> set;
    public LinkedHashSetExample() {
        this.set = new LinkedHashSet<>();
    }
    public void addString(String string) {
        set.add(string);
    }
    public void printSet() {
        System.out.println(set);
    }
}
