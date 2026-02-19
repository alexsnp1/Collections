package LinkedList.task_4;

public class Main {
    //Создайте LinkedList из целых чисел.
    //Напишите программу, которая вычисляет сумму элементов списка.
    public static void main(String[] args) {
        SumOfElements sumOfElements = new SumOfElements();
        sumOfElements.addNumber(1);
        sumOfElements.addNumber(2);
        sumOfElements.addNumber(7);
        sumOfElements.addNumber(4);
        sumOfElements.addNumber(5);
        sumOfElements.addNumber(8);
        sumOfElements.addNumber(3);
        sumOfElements.addNumber(6);
        sumOfElements.addNumber(9);
        sumOfElements.addNumber(10);
        sumOfElements.sumOfElements();

    }
}
