package TreeMap.task_2;

public class Main {
    //Найдите минимальный и максимальный ключ в TreeMap.
    public static void main(String[] args) {
        MinAndMaxKeySearcher minAndMaxKeySearcher = new MinAndMaxKeySearcher();
        minAndMaxKeySearcher.addPair(1421,"adda");
        minAndMaxKeySearcher.addPair(100,"adda");
        minAndMaxKeySearcher.addPair(50,"adda");
        minAndMaxKeySearcher.addPair(295,"adda");
        minAndMaxKeySearcher.addPair(7,"adda");
        minAndMaxKeySearcher.addPair(35,"adda");
        minAndMaxKeySearcher.printMap();
        minAndMaxKeySearcher.findMinAndMaxKey();
    }
}
