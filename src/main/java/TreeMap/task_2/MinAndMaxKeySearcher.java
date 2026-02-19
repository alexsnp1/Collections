package TreeMap.task_2;

import java.util.Map;
import java.util.TreeMap;

public class MinAndMaxKeySearcher {
    private TreeMap<Integer, String> map;
    public MinAndMaxKeySearcher() {
        this.map = new TreeMap<>();
    }
    public void addPair(Integer key, String value) {
        map.put(key,value);
    }
    public void printMap() {
        System.out.println(map);
    }
    public void findMinAndMaxKey() {
        System.out.println("Минимальный ключ: " + map.firstKey());
        System.out.println("Максимальный ключ: " + map.lastKey());
    }
}