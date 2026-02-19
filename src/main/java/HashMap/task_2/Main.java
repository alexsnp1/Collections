package HashMap.task_2;

import HashMap.task_1.HashMapExample;

public class Main {
    public static void main(String[] args) {
        //Проверьте, есть ли определённое имя в HashMap.
        SpecificNameChecker specificNameChecker = new SpecificNameChecker();
        specificNameChecker.addPair("Alex", 30);
        specificNameChecker.addPair("Anna", 15);
        specificNameChecker.addPair("Bob", 25);
        specificNameChecker.addPair("Alice", 20);
        specificNameChecker.addPair("George", 20);
        specificNameChecker.ifSpecificNameContainsMap("Adam");
        specificNameChecker.ifSpecificNameContainsMap("Alex");
    }
}
