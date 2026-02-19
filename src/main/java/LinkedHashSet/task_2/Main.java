package LinkedHashSet.task_2;

import java.util.LinkedHashSet;

public class Main {
    //Напишите метод, который добавляет элемент в LinkedHashSet, но не добавляет дубликаты.
    public static void main(String[] args) {
        UniqueElements uniqueElements = new UniqueElements();
        LinkedHashSet<String> set = new LinkedHashSet<>();
        uniqueElements.addUnique(set, "apple");
        uniqueElements.addUnique(set, "dog");
        uniqueElements.addUnique(set, "apple");
        System.out.println(set);
    }
}
