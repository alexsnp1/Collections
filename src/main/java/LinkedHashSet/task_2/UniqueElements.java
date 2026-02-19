package LinkedHashSet.task_2;

import java.util.LinkedHashSet;

public class UniqueElements {
    public void addUnique(LinkedHashSet<String> set, String element) {
        if (!set.contains(element)) {
            set.add(element);
        }
        }
}
