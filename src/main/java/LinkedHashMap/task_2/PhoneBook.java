package LinkedHashMap.task_2;

import java.util.LinkedHashMap;
import java.util.Map;

public class PhoneBook {
    private Map<String, String> book;
    public PhoneBook() {
        this.book = new LinkedHashMap<>();
    }
    public void addContact(String name, String phone) {
        book.put(name,phone);
    }
    public void searchContact(String name) {
        if (book.get(name)!=null) {
            System.out.println(book.get(name));
        } else {
            System.out.println("Такого контакта нет");
        }
    }
}
