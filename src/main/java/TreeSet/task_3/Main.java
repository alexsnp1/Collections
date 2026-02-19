package TreeSet.task_3;

public class Main {
    public static void main(String[] args) {
        TheNearestNumbersFinder theNearestNumbersFinder = new TheNearestNumbersFinder();
        theNearestNumbersFinder.addNumber(1);
        theNearestNumbersFinder.addNumber(100);
        theNearestNumbersFinder.addNumber(30);
        theNearestNumbersFinder.addNumber(70);
        theNearestNumbersFinder.findClosest(5);
    }
}
