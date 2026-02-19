package HashSet.task_4;

public class Main {
    //Создайте HashSet, содержащий набор имен. Напишите программу,
    //которая проверяет, содержится ли ваше имя в множестве, и выводит соответствующее сообщение.
    public static void main(String[] args) {
        CheckingName checkingName = new CheckingName();
        checkingName.addName("Alex");
        checkingName.addName("Bob");
        checkingName.addName("Mathew");
        checkingName.checkName("Adam");
        checkingName.checkName("Alex");
    }
}
