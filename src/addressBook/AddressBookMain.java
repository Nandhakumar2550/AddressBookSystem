package addressBook;

import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AddressBook ab = new AddressBook();

        System.out.println("Welcome to Address Book");

        // loop → add multiple contacts
        while (true) {

            System.out.print("Enter First Name: ");
            String first = sc.nextLine();

            System.out.print("Enter Last Name: ");
            String last = sc.nextLine();

            System.out.print("Enter City: ");
            String city = sc.nextLine();

            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            Contact c = new Contact(first, last, "", city, "", "", phone, "");

            ab.addContact(c); // add to list

            System.out.print("Add another? (yes/no): ");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("no"))
                break;
        }

        System.out.println("\nAll Contacts:");
        ab.display(); // display all

        sc.close();
    }
}