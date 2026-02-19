package HashSet.task_3;

import java.util.Arrays;
import java.util.List;

public class Main {
    //Реализуйте метод, который принимает List<String> и возвращает Set<String> без дубликатов.
    public static void main(String[] args) {
        ListToSetConverter listToSetConverter = new ListToSetConverter();
        List<String> list = Arrays.asList("5", "2", "3", "2", "2");
        System.out.println(listToSetConverter.listToSetConverter(list));

    }
}
