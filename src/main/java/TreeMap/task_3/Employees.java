package TreeMap.task_3;

import java.util.TreeMap;

public class Employees {
    private TreeMap<Integer, String> map;

    public Employees() {
        this.map = new TreeMap<>();
    }

    public void addPair(Integer id, String name) {
        map.put(id, name);
    }

    public void findClosestLargerId(Integer higher) {
        if (map.higherKey(higher) != null) {
            System.out.println("The closest larger id is " + map.higherKey(higher));
        } else {
            System.out.println("There is no larger id in this list");
        }
    }
}
