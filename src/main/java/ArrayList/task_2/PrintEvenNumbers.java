package ArrayList.task_2;

import java.util.ArrayList;
import java.util.List;

public class PrintEvenNumbers {
    private List<Integer> list;
    public PrintEvenNumbers() {
        this.list = new ArrayList<>();
    }
    public void addNumber(Integer number) {
        list.add(number);
    }
    public void printEvenNumbers() {
        for(Integer number : list) {
            if(number % 2 == 0) {
                System.out.println(number);
            }
        }
    }
}
