package addressBook;

import java.util.ArrayList;
import java.util.HashMap;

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

    // UC9
    public void viewByCity(String city) {
        if (cityMap.containsKey(city))
            for (Contact c : cityMap.get(city))
                c.display();
        else
            System.out.println("No contacts in this city");
    }

    public void viewByState(String state) {
        if (stateMap.containsKey(state))
            for (Contact c : stateMap.get(state))
                c.display();
        else
            System.out.println("No contacts in this state");
    }

    // UC10 → count by city
    public void countByCity(String city) {

        if (cityMap.containsKey(city))
            System.out.println("Count in " + city + ": " + cityMap.get(city).size());
        else
            System.out.println("No contacts in this city");
    }

    // UC10 → count by state
    public void countByState(String state) {

        if (stateMap.containsKey(state))
            System.out.println("Count in " + state + ": " + stateMap.get(state).size());
        else
            System.out.println("No contacts in this state");
    }
}