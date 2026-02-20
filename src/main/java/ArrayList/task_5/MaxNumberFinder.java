package ArrayList.task_5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class MaxNumberFinder {
    private List<Integer> list;

    public MaxNumberFinder() {
        this.list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10,1));
    }
    public void findMaxNumber() {
        int maxNumber = list.get(0);
        for (int number : list) {
            if (number > maxNumber) {
                maxNumber = number;
            }
        }
        System.out.println(maxNumber);
    }
}
