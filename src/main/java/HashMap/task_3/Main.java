package HashMap.task_3;

public class Main {
    //Реализуйте метод, который печатает из HashMap всех пользователей младше 18 лет.
    public static void main(String[] args) {
        UnderAgesPrinter underAgesPrinter = new UnderAgesPrinter();
        underAgesPrinter.addPair("Alex", 30);
        underAgesPrinter.addPair("Adam", 17);
        underAgesPrinter.addPair("Sarah", 13);
        underAgesPrinter.addPair("Elsa", 15);
        underAgesPrinter.addPair("Teo", 1);
        underAgesPrinter.printUnderage();
    }

}
