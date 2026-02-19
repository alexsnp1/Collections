package ArrayDeque.task_3;

public class Main {
    //Используйте ArrayDeque как очередь:
    // добавьте элементы в начало и конец, извлеките из обоих концов.
    public static void main(String[] args) {
        Queue queue= new Queue();
        queue.addElementToTheTop(3);
        queue.addElementToTheTop(5);
        queue.addElementToTheTop(7);
        queue.addElementToTheEnd(2);
        queue.addElementToTheEnd(4);
        queue.addElementToTheEnd(6);
        queue.printElements();
        queue.removeElementFromTheTop();
        queue.removeElementFromTheEnd();
    }
}
