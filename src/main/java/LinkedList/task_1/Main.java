package LinkedList.task_1;

public class Main {
    //Создайте LinkedList и добавьте в него 5 строк. Выведите все элементы списка.
    public static void main(String[] args) {
        LinkedListExample linkedListExample = new LinkedListExample();
        linkedListExample.addString("a");
        linkedListExample.addString("b");
        linkedListExample.addString("c");
        linkedListExample.addString("d");
        linkedListExample.addString("e");
        linkedListExample.printList();
    }
}
