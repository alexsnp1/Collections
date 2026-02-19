package ArrayList.task_3;

public class Main {
    //Создайте ArrayList из строк. Найдите в нём самую длинную строку и выведите её
    public static void main(String[] args) {
        LongStringSearcher longStringSearcher = new LongStringSearcher();
        System.out.println(longStringSearcher.searchLongString());
    }
}
