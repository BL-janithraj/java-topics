package Day28;

import java.util.HashMap;
import java.util.Map;

public class AddressBookSystem {

    private Map<String, AddressBook> addressBooks = new HashMap<>();

    public void addAddressBook(String name) {
        addressBooks.put(name, new AddressBook());
    }

    public AddressBook getAddressBook(String name) {
        return addressBooks.get(name);
    }
}

