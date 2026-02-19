package HashSet.task_4;

import java.util.HashSet;
import java.util.Set;

public class CheckingName {
    private Set<String> set;
    public CheckingName() {
        this.set = new HashSet<>();
    }
    public void addName(String name) {
        set.add(name);
    }
    public void checkName(String name) {
        set.contains(name);
        if (set.contains(name)) {
            System.out.println("name "+ name + " contains in this set");
        }
    }
}
