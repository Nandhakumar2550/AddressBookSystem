package addressBook;

import java.util.Scanner;
// UC2 → user input

public class AddressBookMain {

    public static void main(String[] args) {
        // main → program starts

        Scanner sc = new Scanner(System.in);

        AddressBookSystem system = new AddressBookSystem();
        // UC6 → manage multiple books

        System.out.print("Enter AddressBook Name: ");
        String bookName = sc.nextLine();

        system.addAddressBook(bookName);

        AddressBook ab = system.getAddressBook(bookName);

        while (true) {
            // UC5 → loop for multiple contacts

            System.out.print("Enter First Name: ");
            String first = sc.nextLine();

            System.out.print("Enter Last Name: ");
            String last = sc.nextLine();

            System.out.print("Enter City: ");
            String city = sc.nextLine();

            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            Contact c = new Contact(first, last, "", city, "", "", phone, "");
            // create contact

            ab.addContact(c);

            System.out.print("Add another? (yes/no): ");
            if (sc.nextLine().equalsIgnoreCase("no"))
                break;
        }

        ab.display();
        // display all contacts

        sc.close();
    }
}