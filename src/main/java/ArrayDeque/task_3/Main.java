package ArrayDeque.task_3;

public class Main {
    //Используйте ArrayDeque как очередь:
    // добавьте элементы в начало и конец, извлеките из обоих концов.
    public static void main(String[] args) {
        Queue queue= new Queue();
        queue.addLast(3);
        queue.addLast(5);
        queue.addLast(7);
        queue.addFirst(2);
        queue.addFirst(4);
        queue.addFirst(6);
        queue.printElements();
        queue.removeElementFromTheTop();
        queue.removeElementFromTheEnd();
    }
}
