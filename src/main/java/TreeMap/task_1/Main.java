package TreeMap.task_1;

public class Main {
    // Создайте TreeMap и добавьте 5 ключей (имена) и значений (баллы).
    // Выведите отсортированные данные.
    public static void main(String[] args) {
        TreeMapExample treeMapExample = new TreeMapExample();
        treeMapExample.addPair("Alex", 1);
        treeMapExample.addPair("Bob", 3);
        treeMapExample.addPair("John", 4);
        treeMapExample.addPair("David", 3);
        treeMapExample.addPair("Bryan", 2);
        treeMapExample.printMap();
    }
}
