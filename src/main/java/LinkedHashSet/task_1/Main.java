package LinkedHashSet.task_1;

public class Main {
    //Создайте LinkedHashSet и добавьте в него 5 строк. Проверьте порядок элементов при выводе.
    public static void main(String[] args) {
        LinkedHashSetExample linkedHashSetExample = new LinkedHashSetExample();
        linkedHashSetExample.addString("Yoga");
        linkedHashSetExample.addString("Hex");
        linkedHashSetExample.addString("Ann");
        linkedHashSetExample.addString("Draw");
        linkedHashSetExample.printSet();
    }
}
