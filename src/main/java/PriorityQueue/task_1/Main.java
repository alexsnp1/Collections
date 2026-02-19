package PriorityQueue.task_1;

public class Main {
    //Создайте PriorityQueue и добавьте 5 чисел. Выведите их в порядке удаления.
    public static void main(String[] args) {
        PriorityQueueExample priorityQueueExample = new PriorityQueueExample();
        priorityQueueExample.addNumber(1);
        priorityQueueExample.addNumber(7);
        priorityQueueExample.addNumber(5);
        priorityQueueExample.addNumber(3);
        priorityQueueExample.printPriorityQueue();
    }
}
