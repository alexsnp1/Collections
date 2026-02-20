package LinkedHashMap.task_3;

import java.util.LinkedHashMap;
import java.util.Map;

public class ViewingHistory {
    private LinkedHashMap<String, String> map;

    public ViewingHistory() {
        this.map = new LinkedHashMap<>();
    }
    public void addPair(String identifier, String name) {
        map.put(identifier, name);
        if (map.size() > 10) {
            map.remove(map.keySet().iterator().next());
            }
        }
        public void printHistory() {
            for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println(entry);
        }
    }
}
