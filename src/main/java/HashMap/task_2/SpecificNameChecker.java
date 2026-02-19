package HashMap.task_2;

import java.util.HashMap;
import java.util.Map;

public class SpecificNameChecker {
    private Map<String, Integer> map;

    public SpecificNameChecker() {
        this.map = new HashMap<>();
    }

    public void addPair(String name, Integer age) {
        map.put(name, age);
    }

    public void ifSpecificNameContainsMap(String key) {
        if (map.containsKey(key)) {
            System.out.println("Имя " + key + " есть в мапе");
        } else {
            System.out.println("Такого имени нет в мапе");
        }
    }
}
