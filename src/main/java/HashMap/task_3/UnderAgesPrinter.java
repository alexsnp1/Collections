package HashMap.task_3;

import java.util.HashMap;
import java.util.Map;

public class UnderAgesPrinter {
    private Map<String, Integer> map;
    public UnderAgesPrinter() {
        this.map = new HashMap<>();
    }
    public Map<String, Integer> getMap() {
        return map;
    }
    public void addPair(String name, int age) {
        map.put(name, age);
    }
    public void printUnderage() {
    for (Map.Entry<String, Integer> entry : map.entrySet()) {
        if (entry.getValue() < 18) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
    }
}
