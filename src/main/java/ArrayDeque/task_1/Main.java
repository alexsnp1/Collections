package ArrayDeque.task_1;

public class Main {
    //Создайте ArrayDeque, добавьте 5 элементов и выведите их.
    public static void main(String[] args) {
        ArrayDequeExample arrayDequeExample = new ArrayDequeExample();
        arrayDequeExample.addNumber(2);
        arrayDequeExample.addNumber(5);
        arrayDequeExample.addNumber(3);
        arrayDequeExample.addNumber(5);
        arrayDequeExample.addNumber(1);
        arrayDequeExample.printNumber();
    }
}
