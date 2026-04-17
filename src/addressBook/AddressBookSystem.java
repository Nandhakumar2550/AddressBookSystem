package addressBook;

import java.util.HashMap;

public class AddressBookSystem {

    HashMap<String, AddressBook> books = new HashMap<>();
    // UC6 → store multiple address books

    public void addAddressBook(String name) {
        books.put(name, new AddressBook());
    }

    public AddressBook getAddressBook(String name) {
        return books.get(name);
    }

    // UC8 → search by city
    public void searchByCity(String city) {

        boolean found = false;

        for (AddressBook ab : books.values()) {
            // loop all address books

            for (Contact c : ab.contacts) {
                // loop contacts

                if (c.city.equalsIgnoreCase(city)) {
                    c.display();
                    found = true;
                }
            }
        }

        if (!found)
            System.out.println("No contact found in city");
    }

    // UC8 → search by state
    public void searchByState(String state) {

        boolean found = false;

        for (AddressBook ab : books.values()) {

            for (Contact c : ab.contacts) {

                if (c.state.equalsIgnoreCase(state)) {
                    c.display();
                    found = true;
                }
            }
        }

        if (!found)
            System.out.println("No contact found in state");
    }
}