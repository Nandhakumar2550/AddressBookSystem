import java.util.Scanner; // New Concept → User input

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Address Book");

        // Input → taking data from user
        System.out.print("Enter First Name: ");
        String first = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String last = sc.nextLine();

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        // Object Creation
        Contact c = new Contact(first, last, "", city, "", "", phone, "");

        AddressBook ab = new AddressBook();

        // New Method Call → add contact
        ab.addContact(c);

        ab.display();

        sc.close();
    }
}