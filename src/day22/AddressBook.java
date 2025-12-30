package day22;
import java.util.*;
import java.util.stream.Collectors;

public class AddressBook {
    private String name;
    private List<ContactPerson> contacts = new ArrayList<>();

    public AddressBook(String name) {
        this.name = name;
    }

    // UC 4 – Add Multiple Contacts
    public void addContact(ContactPerson person) {
        // UC 6 – Duplicate Check using Stream
        boolean exists = contacts.stream()
                .anyMatch(p -> p.equals(person));

        if (exists) {
            System.out.println("Duplicate contact not allowed");
        } else {
            contacts.add(person);
            System.out.println("Contact added successfully");
        }
    }

    // UC 2 – Edit Contact
    public void editContact(String firstName, String lastName, String city) {
        contacts.stream()
                .filter(p -> p.firstName.equalsIgnoreCase(firstName)
                        && p.lastName.equalsIgnoreCase(lastName))
                .forEach(p -> p.city = city);
    }

    // UC 3 – Delete Contact
    public void deleteContact(String firstName, String lastName) {
        contacts.removeIf(p ->
                p.firstName.equalsIgnoreCase(firstName)
                        && p.lastName.equalsIgnoreCase(lastName));
    }

    public List<ContactPerson> getContacts() {
        return contacts;
    }
}

