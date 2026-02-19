package LinkedHashMap.task_3;

public class Main {
    //Создайте LinkedHashMap, который хранит историю просмотров пользователя (максимум 10 элементов).
    public static void main(String[] args) {
        ViewingHistory viewingHistory = new ViewingHistory();
        viewingHistory.addPair("121", "googled");
        viewingHistory.addPair("122", "google");
        viewingHistory.addPair("123", "googl");
        viewingHistory.addPair("124", "goog");
        viewingHistory.addPair("125", "goo");
        viewingHistory.addPair("126", "go");
        viewingHistory.addPair("127", "g");
        viewingHistory.addPair("128", "yandex");
        viewingHistory.addPair("129", "yande");
        viewingHistory.addPair("130", "yand");
        viewingHistory.addPair("132", "yan");
        viewingHistory.addPair("133", "ya");
        viewingHistory.addPair("133", "y");
        viewingHistory.printHistory();
    }
}
