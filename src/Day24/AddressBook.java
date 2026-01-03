package Day24;

import java.util.*;
import java.util.stream.Collectors;

public class AddressBook {
    private String name;
    private List<ContactPerson> contacts = new ArrayList<>();

    public AddressBook(String name) {
        this.name = name;
    }

    public List<ContactPerson> getContacts() {
        return contacts;
    }

    // UC-1 & UC-6
    public void addContact(ContactPerson person) {
        boolean exists = contacts.stream().anyMatch(p -> p.equals(person));
        if (exists) {
            System.out.println("Duplicate contact not allowed.");
        } else {
            contacts.add(person);
            System.out.println("Contact added successfully.");
        }
    }

    // UC-2
    public void editContact(String firstName, Scanner sc) {
        contacts.stream()
                .filter(p -> p.getFirstName().equalsIgnoreCase(firstName))
                .findFirst()
                .ifPresentOrElse(p -> {
                    System.out.print("Enter new city: ");
                    p.setCity(sc.next());
                    System.out.print("Enter new state: ");
                    p.setState(sc.next());
                    System.out.println("Contact updated.");
                }, () -> System.out.println("Person not found"));
    }

    // UC-3
    public void deleteContact(String firstName) {
        boolean removed = contacts.removeIf(p ->
                p.getFirstName().equalsIgnoreCase(firstName));
        System.out.println(removed ? "Contact deleted." : "Person not found.");
    }

    // UC-10
    public void sortByName() {
        contacts.stream()
                .sorted(Comparator.comparing(ContactPerson::getFirstName))
                .forEach(System.out::println);
    }

    // UC-11
    public void sortByCity() {
        contacts.stream()
                .sorted(Comparator.comparing(ContactPerson::getCity))
                .forEach(System.out::println);
    }

    public void sortByState() {
        contacts.stream()
                .sorted(Comparator.comparing(ContactPerson::getState))
                .forEach(System.out::println);
    }

    public void sortByZip() {
        contacts.stream()
                .sorted(Comparator.comparing(ContactPerson::getZip))
                .forEach(System.out::println);
    }
}

