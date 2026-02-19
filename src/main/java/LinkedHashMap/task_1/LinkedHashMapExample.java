package LinkedHashMap.task_1;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {
    private Map<String, Integer> map;
    public LinkedHashMapExample() {
        this.map = new LinkedHashMap<>();
    }
    public void addPair(String name, Integer age) {
        map.put(name, age);
    }
    public void printMap() {
        System.out.println(map);
    }
}
