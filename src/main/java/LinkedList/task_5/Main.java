package LinkedList.task_5;

public class Main {
    //Используйте ListIterator для прохода по LinkedList в обоих направлениях.
    public static void main(String[] args) {
        ListIteratorCheck listIteratorCheck = new ListIteratorCheck();
        listIteratorCheck.addNumber(1);
        listIteratorCheck.addNumber(2);
        listIteratorCheck.addNumber(3);
        listIteratorCheck.addNumber(4);
        listIteratorCheck.addNumber(6);
        listIteratorCheck.addNumber(5);
        listIteratorCheck.addNumber(7);
        listIteratorCheck.addNumber(9);
        listIteratorCheck.addNumber(8);
        listIteratorCheck.addNumber(10);
        listIteratorCheck.checkListBothDirection();
    }
}
