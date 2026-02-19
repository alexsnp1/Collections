package LinkedList.task_4;

import java.util.LinkedList;
import java.util.List;

public class SumOfElements {
    private List<Integer> list;
    public SumOfElements() {
        this.list = new LinkedList<>();
    }
    public void addNumber(int number) {
        list.add(number);
    }
    public void sumOfElements() {
        int sum = 0;
        for (int number : list) {
            sum = sum + number;
        }
        System.out.println(sum);
    }
}
