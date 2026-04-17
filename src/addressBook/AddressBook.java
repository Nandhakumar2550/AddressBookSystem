package addressBook;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;
// NEW → sorting
import java.util.Comparator;
// NEW → custom compare

public class AddressBook {

    ArrayList<Contact> contacts = new ArrayList<>();

    HashMap<String, ArrayList<Contact>> cityMap = new HashMap<>();
    HashMap<String, ArrayList<Contact>> stateMap = new HashMap<>();

    public void addContact(Contact contact) {

        for (Contact c : contacts) {
            if (c.equals(contact)) {
                System.out.println("Duplicate Contact! Not Added");
                return;
            }
        }

        contacts.add(contact);

        cityMap.computeIfAbsent(contact.city, k -> new ArrayList<>()).add(contact);
        stateMap.computeIfAbsent(contact.state, k -> new ArrayList<>()).add(contact);
    }

    public void display() {
        for (Contact c : contacts)
            c.display();
    }

    // UC11 → sort by name
    public void sortByName() {

        Collections.sort(contacts, new Comparator<Contact>() {
            public int compare(Contact c1, Contact c2) {
                return c1.firstName.compareToIgnoreCase(c2.firstName);
            }
        });

        System.out.println("Contacts sorted by name");
    }
}