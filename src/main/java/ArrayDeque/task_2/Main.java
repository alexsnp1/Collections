package ArrayDeque.task_2;

public class Main {
    //Используйте ArrayDeque как стек: добавьте элементы и извлеките их в обратном порядке.
    public static void main(String[] args) {
        StackExample stackExample = new StackExample();
        stackExample.addNumber(2);
        stackExample.addNumber(8);
        stackExample.addNumber(6);
        stackExample.addNumber(2);
        stackExample.addNumber(10);
        stackExample.printDeque();
    }
}
