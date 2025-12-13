package day10;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Dictionary: AddressBook Name → AddressBook Instance
        Map<String, AddressBook> addressBookMap = new HashMap<>();

        System.out.println("Welcome to Address Book System");

        boolean running = true;

        while (running) {

            System.out.println("\nMain Menu:");
            System.out.println("1. Add New Address Book");
            System.out.println("2. Select Address Book");
            System.out.println("3. List All Address Books");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                // UC6: Create a new Address Book
                case 1:
                    System.out.print("Enter new Address Book Name: ");
                    String bookName = scanner.nextLine();

                    if (addressBookMap.containsKey(bookName)) {
                        System.out.println("Address Book with this name already exists!");
                    } else {
                        addressBookMap.put(bookName, new AddressBook());
                        System.out.println("Address Book '" + bookName + "' created successfully!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Address Book Name to access: ");
                    String selectName = scanner.nextLine();

                    AddressBook selectedBook = addressBookMap.get(selectName);

                    if (selectedBook == null) {
                        System.out.println("No Address Book found with this name.");
                    } else {
                        System.out.println("Now working on Address Book: " + selectName);
                        addressBookMenu(scanner, selectedBook);
                    }
                    break;

                case 3:
                    System.out.println("\nAvailable Address Books:");
                    if (addressBookMap.isEmpty()) {
                        System.out.println("No Address Books created yet.");
                    } else {
                        for (String name : addressBookMap.keySet()) {
                            System.out.println("- " + name);
                        }
                    }
                    break;

                case 4:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }

    // Sub-menu for a selected Address Book
    private static void addressBookMenu(Scanner scanner, AddressBook addressBook) {

        boolean running = true;

        while (running) {
            System.out.println("\nAddress Book Menu:");
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Display Contacts");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter First Name: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Enter Last Name: ");
                    String lastName = scanner.nextLine();

                    System.out.print("Enter Address: ");
                    String address = scanner.nextLine();

                    System.out.print("Enter City: ");
                    String city = scanner.nextLine();

                    System.out.print("Enter State: ");
                    String state = scanner.nextLine();

                    System.out.print("Enter Zip: ");
                    String zip = scanner.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phoneNumber = scanner.nextLine();

                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();

                    Contact newContact = new Contact(firstName, lastName, address, city, state, zip, phoneNumber, email);
                    addressBook.addContact(newContact);
                    break;

                case 2:
                    System.out.print("Enter First Name of the contact to edit: ");
                    String editName = scanner.nextLine();
                    addressBook.editContact(editName);
                    break;

                case 3:
                    System.out.print("Enter First Name of the contact to delete: ");
                    String deleteName = scanner.nextLine();
                    addressBook.deleteContact(deleteName);
                    break;

                case 4:
                    addressBook.displayContacts();
                    break;

                case 5:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
