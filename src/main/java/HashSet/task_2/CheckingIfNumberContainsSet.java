package HashSet.task_2;

import java.util.HashSet;
import java.util.Set;

public class CheckingIfNumberContainsSet {
    private Set<Integer> set;
    public CheckingIfNumberContainsSet() {
        this.set = new HashSet<>();
    }
    public void addNumber(Integer number) {
        set.add(number);
    }
    public void checkIfNumberContainsSet(Integer number) {
        System.out.println(set.contains(number));
    }
}
