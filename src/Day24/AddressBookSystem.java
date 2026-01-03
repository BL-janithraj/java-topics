package Day24;

import java.util.*;
import java.util.stream.Collectors;

public class AddressBookSystem {
    private Map<String, AddressBook> addressBooks = new HashMap<>();

    // UC-5
    public AddressBook getOrCreateAddressBook(String name) {
        return addressBooks.computeIfAbsent(name, AddressBook::new);
    }

    // UC-7
    public void searchPersonByCityOrState(String value) {
        addressBooks.values().stream()
                .flatMap(ab -> ab.getContacts().stream())
                .filter(p -> p.getCity().equalsIgnoreCase(value)
                        || p.getState().equalsIgnoreCase(value))
                .forEach(System.out::println);
    }

    // UC-8
    public void viewPersonsByCityOrState() {
        Map<String, List<ContactPerson>> cityMap =
                addressBooks.values().stream()
                        .flatMap(ab -> ab.getContacts().stream())
                        .collect(Collectors.groupingBy(ContactPerson::getCity));

        cityMap.forEach((city, persons) -> {
            System.out.println(city + " -> " + persons);
        });
    }

    // UC-9
    public void countByCityOrState() {
        Map<String, Long> cityCount =
                addressBooks.values().stream()
                        .flatMap(ab -> ab.getContacts().stream())
                        .collect(Collectors.groupingBy(
                                ContactPerson::getCity, Collectors.counting()));

        cityCount.forEach((city, count) ->
                System.out.println(city + " : " + count));
    }
}

