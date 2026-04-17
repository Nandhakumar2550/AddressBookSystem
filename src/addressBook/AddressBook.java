package addressBook;

import java.util.Scanner;

public class AddressBook {

    Contact contact;

    public void addContact(Contact contact) {
        this.contact = contact;
    }

    public void display() {
        if (contact != null)
            contact.display();
    }

    // New Concept → Edit contact using name
    public void editContact(String name) {

        if (contact != null && contact.firstName.equals(name)) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter New City: ");
            contact.city = sc.nextLine();   // update field

            System.out.print("Enter New Phone: ");
            contact.phone = sc.nextLine(); // update field

            System.out.println("Contact Updated");
        } else {
            System.out.println("Contact Not Found");
        }
    }
}