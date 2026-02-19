package LinkedList.task_2;

public class Main {
    //Реализуйте очередь задач с LinkedList.
    // Добавьте 3 задачи и обработайте их в порядке поступления.
    public static void main(String[] args) {
        TasksQueue tasksQueue = new TasksQueue();
        tasksQueue.addTasks("Помыть пол");
        tasksQueue.addTasks("Вымыть посуду");
        tasksQueue.addTasks("Убраться");
        tasksQueue.processTask();
    }
}
