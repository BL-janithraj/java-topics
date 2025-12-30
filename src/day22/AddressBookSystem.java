package day22;
import java.util.*;
import java.util.stream.Collectors;

public class AddressBookSystem {

    private Map<String, AddressBook> addressBookMap = new HashMap<>();

    public void addAddressBook(String name) {
        addressBookMap.put(name, new AddressBook(name));
    }

    public AddressBook getAddressBook(String name) {
        return addressBookMap.get(name);
    }

    // UC 7 – Search Person by City or State
    public List<ContactPerson> searchByCityOrState(String value) {
        return addressBookMap.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .filter(p -> p.city.equalsIgnoreCase(value)
                        || p.state.equalsIgnoreCase(value))
                .collect(Collectors.toList());
    }

    // UC 8 – View Persons by City
    public Map<String, List<ContactPerson>> viewByCity() {
        return addressBookMap.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .collect(Collectors.groupingBy(p -> p.city));
    }

    // UC 8 – View Persons by State
    public Map<String, List<ContactPerson>> viewByState() {
        return addressBookMap.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .collect(Collectors.groupingBy(p -> p.state));
    }

    // UC 9 & UC 10 – Count by City or State
    public Map<String, Long> countByCity() {
        return addressBookMap.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .collect(Collectors.groupingBy(p -> p.city, Collectors.counting()));
    }

    public Map<String, Long> countByState() {
        return addressBookMap.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .collect(Collectors.groupingBy(p -> p.state, Collectors.counting()));
    }
}
