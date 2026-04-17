
public class AddressBook {

    Contact contact;

    // New Concept → Method to store object
    public void addContact(Contact contact) {
        this.contact = contact;
    }

    // Method → display stored object
    public void display() {
        if (contact != null)
            contact.display();
    }
}