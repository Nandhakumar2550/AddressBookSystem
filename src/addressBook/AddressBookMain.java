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

            System.out.print("Enter Zip: ");   // UC12 NEW
            String zip = sc.nextLine();

            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            Contact c = new Contact(first, last, "", city, state, zip, phone, "");

            ab.addContact(c);

            System.out.print("Add another? (yes/no): ");
            if (sc.nextLine().equalsIgnoreCase("no"))
                break;
        }

        // UC12 → sorting options
        System.out.println("\nSort by City:");
        ab.sortByCity();
        ab.display();

        System.out.println("\nSort by State:");
        ab.sortByState();
        ab.display();

        System.out.println("\nSort by Zip:");
        ab.sortByZip();
        ab.display();

        sc.close();
    }
}