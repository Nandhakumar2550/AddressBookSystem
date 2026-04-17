package addressBook;

public class AddressBook {

    Contact contact;

    public void addContact(Contact contact) {
        this.contact = contact;
    }

    public void display() {
        if (contact != null)
            contact.display();
        else
            System.out.println("No Contact");
    }

    // UC3 → edit (already exists)
    public void editContact(String name) {
        if (contact != null && contact.firstName.equals(name)) {
            contact.city = "UpdatedCity";
            contact.phone = "0000000000";
        }
    }

    // UC4 → NEW METHOD (Delete)
    public void deleteContact(String name) {

        if (contact != null && contact.firstName.equals(name)) {
            contact = null; // delete contact
            System.out.println("Contact Deleted");
        } else {
            System.out.println("Contact Not Found");
        }
    }
}