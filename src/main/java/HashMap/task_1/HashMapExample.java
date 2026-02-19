package HashMap.task_1;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    private Map<String,Integer> map;
    public HashMapExample() {
        this.map = new HashMap<>();
    }
    public void addPair(String name, Integer age) {
        map.put(name,age);
    }
//    public void printHashMap() {
//        System.out.println(map);
//    }
    public void printHashMap() {
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ": " +  entry.getValue());
        }
    }
}
