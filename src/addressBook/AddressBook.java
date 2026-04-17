package addressBook;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;
import java.util.Comparator;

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
        Collections.sort(contacts, (c1, c2) ->
                c1.firstName.compareToIgnoreCase(c2.firstName));
    }

    // UC12 → sort by city
    public void sortByCity() {
        Collections.sort(contacts, (c1, c2) ->
                c1.city.compareToIgnoreCase(c2.city));
    }

    // UC12 → sort by state
    public void sortByState() {
        Collections.sort(contacts, (c1, c2) ->
                c1.state.compareToIgnoreCase(c2.state));
    }

    // UC12 → sort by zip
    public void sortByZip() {
        Collections.sort(contacts, (c1, c2) ->
                c1.zip.compareTo(c2.zip));
    }
}