package LinkedHashMap.task_1;

public class Main {
    //Создайте LinkedHashMap и добавьте в него 5 элементов.  Выведите их в порядке добавления.
    public static void main(String[] args) {
        LinkedHashMapExample linkedHashMapExample = new LinkedHashMapExample();
        linkedHashMapExample.addPair("Alex", 20);
        linkedHashMapExample.addPair("Anne", 15);
        linkedHashMapExample.addPair("Alice", 15);
        linkedHashMapExample.addPair("Eva", 15);
        linkedHashMapExample.addPair("Sofia", 15);
        linkedHashMapExample.printMap();
    }
}
