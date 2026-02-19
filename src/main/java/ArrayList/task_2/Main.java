package ArrayList.task_2;

public class Main {
    //Напишите программу, которая выводит все чётные числа из ArrayList.
    public static void main(String[] args) {
        PrintEvenNumbers printEvenNumbers = new PrintEvenNumbers();
        printEvenNumbers.addNumber(1);
        printEvenNumbers.addNumber(2);
        printEvenNumbers.addNumber(3);
        printEvenNumbers.addNumber(4);
        printEvenNumbers.addNumber(5);
        printEvenNumbers.addNumber(6);
        printEvenNumbers.printEvenNumbers();
    }
}
