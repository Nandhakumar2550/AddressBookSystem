package addressBook;

import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AddressBookSystem system = new AddressBookSystem();

        System.out.print("Enter AddressBook Name: ");
        String bookName = sc.nextLine();

        system.addAddressBook(bookName);
        AddressBook ab = system.getAddressBook(bookName);

        while (true) {

            System.out.print("Enter First Name: ");
            String first = sc.nextLine();

            System.out.print("Enter Last Name: ");
            String last = sc.nextLine();

            System.out.print("Enter City: ");
            String city = sc.nextLine();

            System.out.print("Enter State: ");
            String state = sc.nextLine();

            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            Contact c = new Contact(first, last, "", city, state, "", phone, "");

            ab.addContact(c);

            System.out.print("Add another? (yes/no): ");
            if (sc.nextLine().equalsIgnoreCase("no"))
                break;
        }

        // UC9 → view by city
        System.out.print("\nEnter city to view: ");
        ab.viewByCity(sc.nextLine());

        // UC9 → view by state
        System.out.print("\nEnter state to view: ");
        ab.viewByState(sc.nextLine());

        sc.close();
    }
}