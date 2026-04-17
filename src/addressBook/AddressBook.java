package addressBook;

import java.util.ArrayList;
// UC5 → collection

public class AddressBook {

    ArrayList<Contact> contacts = new ArrayList<>();
    // UC5 → store multiple contacts

    public void addContact(Contact contact) {
        // UC2 + UC7 → add with duplicate check

        for (Contact c : contacts) {
            // UC7 → check duplicate

            if (c.equals(contact)) {
                System.out.println("Duplicate Contact! Not Added");
                return;
            }
        }

        contacts.add(contact);
        System.out.println("Contact Added");
    }

    public void display() {
        // UC2 → display all contacts

        if (contacts.isEmpty())
            System.out.println("No Contacts");
        else
            for (Contact c : contacts)
                c.display();
    }

    public void editContact(String name) {
        // UC3 → edit contact

        for (Contact c : contacts) {
            if (c.firstName.equals(name)) {
                c.city = "UpdatedCity";
                c.phone = "0000000000";
                System.out.println("Contact Updated");
                return;
            }
        }
        System.out.println("Contact Not Found");
    }

    public void deleteContact(String name) {
        // UC4 → delete contact

        for (Contact c : contacts) {
            if (c.firstName.equals(name)) {
                contacts.remove(c);
                System.out.println("Contact Deleted");
                return;
            }
        }
        System.out.println("Contact Not Found");
    }
}