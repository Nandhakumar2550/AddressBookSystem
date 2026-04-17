package addressBook;

import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Address Book");

        System.out.print("Enter First Name: ");
        String first = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String last = sc.nextLine();

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        Contact c = new Contact(first, last, "", city, "", "", phone, "");

        AddressBook ab = new AddressBook();

        ab.addContact(c);

        ab.display();

        // New Feature → Edit contact
        System.out.print("\nEnter name to edit: ");
        String name = sc.nextLine();

        ab.editContact(name);

        System.out.println("\nAfter Edit:");
        ab.display();

        sc.close();
    }
}