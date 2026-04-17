package addressBook;

import java.util.ArrayList; // New → collection

public class AddressBook {

    // NEW → list to store multiple contacts
    ArrayList<Contact> contacts = new ArrayList<>();

    // add contact to list
    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    // display all contacts
    public void display() {

        if (contacts.isEmpty()) {
            System.out.println("No Contacts");
        } else {
            for (Contact c : contacts) { // loop
                c.display();
            }
        }
    }
}