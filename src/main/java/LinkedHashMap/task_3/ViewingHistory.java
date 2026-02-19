package LinkedHashMap.task_3;

import java.util.LinkedHashMap;
import java.util.Map;

public class ViewingHistory {
    private LinkedHashMap<String, String> map;

    public ViewingHistory() {
        this.map = new LinkedHashMap<>();
    }
    public void addPair(String identifier, String name) {
            if (map.size() < 11) {
                map.put(identifier, name);
            } else {
                map.remove(map.keySet().iterator().next());
                map.put(identifier, name);
            }
        }
        public void printHistory() {
            for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println(entry);
        }
    }
}
