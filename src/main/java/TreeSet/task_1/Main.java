package TreeSet.task_1;

public class Main {
    //Создайте TreeSet из 5 чисел и выведите его. Обратите внимание на порядок.
    public static void main(String[] args) {
        TreeSetExample treeSetExample = new TreeSetExample();
        treeSetExample.addNumber(6);
        treeSetExample.addNumber(5);
        treeSetExample.addNumber(2);
        treeSetExample.addNumber(3);
        treeSetExample.addNumber(7);
        treeSetExample.addNumber(2);
        treeSetExample.addNumber(5);
        treeSetExample.addNumber(2);
        treeSetExample.printSet();
    }
}
