package HashSet.task_3;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListToSetConverter {
    public Set<String> listToSetConverter(List<String> list) {
        Set<String> set = new HashSet<>(list);
        set.addAll(list);
        return set;
    }
}

