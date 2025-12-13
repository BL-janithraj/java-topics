package day10;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class AddressBook {

    private List<Contact> contactList;

    public AddressBook() {
        contactList = new ArrayList<>();
    }

    public void addContact(Contact contact) {
        contactList.add(contact);
        System.out.println("Contact added successfully!\n");
    }

    // ✅ UC3 – Edit existing contact by first name
    public void editContact(String name) {
        Scanner scanner = new Scanner(System.in);

        for (Contact contact : contactList) {
            if (contact.getFirstName().equalsIgnoreCase(name)) {
                System.out.println("Contact found! Enter new details:");

                System.out.print("Enter First Name: ");
                contact.setFirstName(scanner.nextLine());

                System.out.print("Enter Last Name: ");
                contact.setLastName(scanner.nextLine());

                System.out.print("Enter Address: ");
                contact.setAddress(scanner.nextLine());

                System.out.print("Enter City: ");
                contact.setCity(scanner.nextLine());

                System.out.print("Enter State: ");
                contact.setState(scanner.nextLine());

                System.out.print("Enter Zip: ");
                contact.setZip(scanner.nextLine());

                System.out.print("Enter Phone Number: ");
                contact.setPhoneNumber(scanner.nextLine());

                System.out.print("Enter Email: ");
                contact.setEmail(scanner.nextLine());

                System.out.println("Contact updated successfully!\n");
                return;
            }
        }

        System.out.println("No contact found with the given name.\n");
    }

    // ✅ UC4 – Delete a contact using first name
    public void deleteContact(String name) {
        Iterator<Contact> iterator = contactList.iterator();

        while (iterator.hasNext()) {
            Contact contact = iterator.next();

            if (contact.getFirstName().equalsIgnoreCase(name)) {
                iterator.remove();
                System.out.println("Contact deleted successfully!\n");
                return;
            }
        }
        System.out.println("No contact found with the given name.\n");
    }

    public void displayContacts() {
        if (contactList.isEmpty()) {
            System.out.println("Address Book is empty.");
            return;
        }

        System.out.println("----- All Contacts -----");
        for (Contact c : contactList) {
            System.out.println(c);
        }
    }
}
