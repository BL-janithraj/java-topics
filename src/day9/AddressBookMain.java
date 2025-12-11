package day9;
import java.util.ArrayList;
import java.util.Scanner;


class Contact {
    String firstName, lastName, phone, email;

    Contact(String firstName, String lastName, String phone, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
    }
}

class AddressBook {
    ArrayList<Contact> contacts = new ArrayList<>();

    void addContact(Contact c) {
        contacts.add(c);
        System.out.println("Contact added successfully!");
    }
}


public class AddressBookMain {

    public static void main(String[] args) {
        System.out.println("Welcome to Address Book Program");

        Scanner sc = new Scanner(System.in);
        AddressBook book = new AddressBook();

        System.out.print("Enter First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        // Create and add contact
        Contact c = new Contact(firstName, lastName, phone, email);
        book.addContact(c);
    }

}
