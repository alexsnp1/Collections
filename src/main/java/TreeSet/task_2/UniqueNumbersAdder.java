package TreeSet.task_2;

import java.util.TreeSet;

public class UniqueNumbersAdder {
    public void addUniqueNumber(TreeSet<Integer> treeSet, int number) {
        if (!treeSet.contains(number)) {
            treeSet.add(number);
        }
        else {
                System.out.println("Number has already been added");
            }
        }
    }
