package addressBook;

import java.util.HashMap;
// UC6 → multiple address books

public class AddressBookSystem {

    HashMap<String, AddressBook> books = new HashMap<>();
    // map → name → AddressBook

    public void addAddressBook(String name) {
        // UC6 → create new book
        books.put(name, new AddressBook());
    }

    public AddressBook getAddressBook(String name) {
        // UC6 → get book
        return books.get(name);
    }
}