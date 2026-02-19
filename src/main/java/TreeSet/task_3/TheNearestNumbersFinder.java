package TreeSet.task_3;

import java.util.TreeSet;

public class TheNearestNumbersFinder {
    TreeSet<Integer> treeSet;

    public TheNearestNumbersFinder() {
        this.treeSet = new TreeSet<>();
    }

    public void addNumber(int number) {
        treeSet.add(number);
    }
    public void findClosest(int value) {
        Integer higher = treeSet.higher(value);
        Integer lower = treeSet.lower(value);
        if (higher!=null) {
            System.out.println("the closest greatest number is " + higher);
        }
        if (lower!=null) {
            System.out.println("the closest smallest number is " + lower);
        }
    }
 }
