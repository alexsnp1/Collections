package ArrayList.task_4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SumOfNumbers {
    private List<Integer> list;

    public SumOfNumbers() {
        this.list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
    }
    public void summarizer() {
        int sum = 0;
        for (int number : list) {
                sum = sum + number;
        }
        System.out.println(sum);
    }
}
