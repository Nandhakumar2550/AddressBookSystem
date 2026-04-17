package addressBook;

import java.util.HashMap; // New → Map

public class AddressBookSystem {

    // NEW → Map to store multiple address books
    HashMap<String, AddressBook> books = new HashMap<>();

    // add new address book
    public void addAddressBook(String name) {
        books.put(name, new AddressBook());
        System.out.println("AddressBook '" + name + "' created");
    }

    // get address book by name
    public AddressBook getAddressBook(String name) {
        return books.get(name);
    }
}