package LinkedList.task_3;

public class Main {
    //Создайте LinkedList, содержащий несколько строк.
    //Напишите программу, которая печатает первый и последний элементы списка.
    public static void main(String[] args) {
        PrintProgram printProgram = new PrintProgram();
        printProgram.addElement("first");
        printProgram.addElement("second");
        printProgram.addElement("third");
        printProgram.addElement("fourth");
        printProgram.addElement("fifth");
        printProgram.printFirstAndLastElements();
    }
}
