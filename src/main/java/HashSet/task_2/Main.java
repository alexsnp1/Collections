package HashSet.task_2;

public class Main {
    //Добавьте в HashSet 10 чисел. Проверьте, содержит ли он заданное число.
    public static void main(String[] args) {
        CheckingIfNumberContainsSet checkingIfNumberContainsSet = new CheckingIfNumberContainsSet();
        checkingIfNumberContainsSet.addNumber(1);
        checkingIfNumberContainsSet.addNumber(2);
        checkingIfNumberContainsSet.addNumber(3);
        checkingIfNumberContainsSet.addNumber(4);
        checkingIfNumberContainsSet.addNumber(5);
        checkingIfNumberContainsSet.checkIfNumberContainsSet(2);
        checkingIfNumberContainsSet.checkIfNumberContainsSet(10);
    }
}
