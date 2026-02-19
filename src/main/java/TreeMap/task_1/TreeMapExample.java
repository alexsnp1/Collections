package TreeMap.task_1;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {
    private Map<String, Integer> map;
    public TreeMapExample() {
        this.map = new TreeMap<>();
    }
    public void addPair(String name, Integer mark) {
        map.put(name,mark);
    }
    public void printMap() {
        System.out.println(map);
    }
}
