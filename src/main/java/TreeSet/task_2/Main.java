package TreeSet.task_2;

import java.util.TreeSet;

public class Main {
    //Напишите метод, который добавляет числа в TreeSet, но не позволяет добавить дубликаты.
    public static void main(String[] args) {
        UniqueNumbersAdder uniqueNumbersAdder = new UniqueNumbersAdder();
        TreeSet<Integer> treeSet = new TreeSet<>();
        treeSet.add(1);
        treeSet.add(4);
        treeSet.add(3);
        treeSet.add(1);
        System.out.println(treeSet);
        uniqueNumbersAdder.addUniqueNumber(treeSet, 5);
        uniqueNumbersAdder.addUniqueNumber(treeSet, 3);
        System.out.println(treeSet);
    }
}
