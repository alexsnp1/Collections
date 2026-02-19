package HashMap.task_1;

public class Main {
    //Создайте HashMap<String, Integer>, добавьте 5 пар (имя – возраст) и выведите все записи.
    public static void main(String[] args) {
        HashMapExample hashMapExample = new HashMapExample();
        hashMapExample.addPair("Alex", 30);
        hashMapExample.addPair("Anna", 15);
        hashMapExample.addPair("Bob", 25);
        hashMapExample.addPair("Alice", 20);
        hashMapExample.addPair("George", 20);
        hashMapExample.printHashMap();
    }
}
