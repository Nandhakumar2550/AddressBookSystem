
public class AddressBookMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Address Book");

        // Object Creation → calling constructor
        Contact c = new Contact(
                "Nandha", "Kumar",
                "Chennai", "Chennai", "TN",
                "600001", "9876543210", "mail@gmail.com"
        );

        // Method Call → display data
        c.display();
    }
}