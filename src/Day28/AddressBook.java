package Day28;

import java.util.*;
import java.util.stream.Collectors;

public class AddressBook {

    private List<ContactPerson> persons = new ArrayList<>();

    // UC1 – Add Person
    public boolean addPerson(ContactPerson person) {
        if (persons.contains(person))
            return false;
        return persons.add(person);
    }

    // UC2 – Edit Person
    public void editPerson(String name, ContactPerson updated) {
        persons.stream()
                .filter(p -> p.getFirstName().equalsIgnoreCase(name))
                .findFirst()
                .ifPresent(p -> {
                    persons.remove(p);
                    persons.add(updated);
                });
    }

    // UC3 – Delete Person
    public void deletePerson(String name) {
        persons.removeIf(p -> p.getFirstName().equalsIgnoreCase(name));
    }

    // UC7 – Search by City/State
    public List<ContactPerson> searchByCity(String city) {
        return persons.stream()
                .filter(p -> p.getCity().equalsIgnoreCase(city))
                .collect(Collectors.toList());
    }

    public List<ContactPerson> searchByState(String state) {
        return persons.stream()
                .filter(p -> p.getState().equalsIgnoreCase(state))
                .collect(Collectors.toList());
    }

    // UC9 – Count by City / State
    public long countByCity(String city) {
        return persons.stream().filter(p -> p.getCity().equalsIgnoreCase(city)).count();
    }

    // UC10 – Sort by Name
    public List<ContactPerson> sortByName() {
        return persons.stream()
                .sorted(Comparator.comparing(ContactPerson::getFirstName))
                .collect(Collectors.toList());
    }

    // UC11 – Sort by City / State / Zip
    public List<ContactPerson> sortByCity() {
        return persons.stream()
                .sorted(Comparator.comparing(ContactPerson::getCity))
                .collect(Collectors.toList());
    }

    public List<ContactPerson> getAllPersons() {
        return persons;
    }
}
