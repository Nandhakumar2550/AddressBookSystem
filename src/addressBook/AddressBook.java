package addressBook;

import java.util.ArrayList;
import java.util.HashMap;

public class AddressBook {

    ArrayList<Contact> contacts = new ArrayList<>();
    // UC5 → list of contacts

    // UC9 → maps for city & state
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
        System.out.println("Contact Added");

        // UC9 → add to city map
        cityMap.computeIfAbsent(contact.city, k -> new ArrayList<>()).add(contact);

        // UC9 → add to state map
        stateMap.computeIfAbsent(contact.state, k -> new ArrayList<>()).add(contact);
    }

    public void display() {
        if (contacts.isEmpty())
            System.out.println("No Contacts");
        else
            for (Contact c : contacts)
                c.display();
    }

    // UC9 → view persons by city
    public void viewByCity(String city) {

        if (cityMap.containsKey(city)) {
            for (Contact c : cityMap.get(city))
                c.display();
        } else {
            System.out.println("No contacts in this city");
        }
    }

    // UC9 → view persons by state
    public void viewByState(String state) {

        if (stateMap.containsKey(state)) {
            for (Contact c : stateMap.get(state))
                c.display();
        } else {
            System.out.println("No contacts in this state");
        }
    }
}