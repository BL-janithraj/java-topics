package day9;
import java.util.ArrayList;
import java.util.Scanner;

class Contact1 {
    String firstName, lastName;

    Contact1(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
}

class AddressBook1 {
    ArrayList<Contact1> contacts = new ArrayList<>();

    void addContact(Contact1 c) {
        contacts.add(c);
        System.out.println("Contact1 added!");
    }

    void deleteContact(String name) {
        boolean removed = contacts.removeIf(c -> c.firstName.equalsIgnoreCase(name));
        if (removed) System.out.println("Contact1 deleted!");
        else System.out.println("No contact found with that name.");
    }

    void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Address Book is empty.");
        } else {
            for (Contact1 c : contacts) {
                System.out.println(c.firstName + " " + c.lastName);
            }
        }
    }
}
public class AddressBookMain2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AddressBook1 book = new AddressBook1();

        // Add sample contacts
        book.addContact(new Contact1("John", "Doe"));
        book.addContact(new Contact1("Jane", "Smith"));

        System.out.println("\nAll Contacts:");
        book.displayContacts();

        // Delete a contact
        System.out.print("\nEnter first name to delete: ");
        String name = sc.nextLine();
        book.deleteContact(name);

        System.out.println("\nUpdated Contacts:");
        book.displayContacts();
    }
}
