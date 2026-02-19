package LinkedHashMap.task_2;

public class Main {
    //Реализуйте телефонную книгу с LinkedHashMap. Добавьте и найдите контакт.
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.addContact("Alex", "5123");
        phoneBook.addContact("Anna", "321");
        phoneBook.addContact("Bob", "3123");
        phoneBook.addContact("Alice", "31231");
        phoneBook.addContact("George", "123");
        phoneBook.searchContact("Alex");
        phoneBook.searchContact("Adam");
    }
}
