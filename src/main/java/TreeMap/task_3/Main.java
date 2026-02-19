package TreeMap.task_3;

public class Main {
//Реализуйте TreeMap, который хранит сотрудников и их ID,
// с возможностью поиска ближайшего большего ID.
    public static void main(String[] args) {
        Employees employees = new Employees();
        employees.addPair(1,"Bob");
        employees.addPair(150,"John");
        employees.addPair(100,"David");
        employees.addPair(200,"Adam");
        employees.addPair(30,"Mathew");
        employees.findClosestLargerId(5);
        employees.findClosestLargerId(1000);
    }
}
