package HashSet.task_1;

public class Main {
    //Создайте HashSet из 5 чисел и выведите его содержимое.
    public static void main(String[] args) {
        HashSetExample hashSetExample = new HashSetExample();
        hashSetExample.addNumber(17);
        hashSetExample.addNumber(3);
        hashSetExample.addNumber(5);
        hashSetExample.addNumber(2);
        hashSetExample.addNumber(7);
        hashSetExample.addNumber(5);
        hashSetExample.printSet();
    }
}
