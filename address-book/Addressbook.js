class AddressBook {
    constructor() {
        this.contacts = [];
    }

        addContact(contact) {
        const isDuplicate = this.contactList.some(
            c => c.firstName === contact.firstName && c.lastName === contact.lastName
        );

        if (isDuplicate)
            throw "Duplicate Contact Not Allowed";

        this.contactList.push(contact);
        console.log("Contact Added Successfully");
    }

        editContact(firstName, lastName, newCity) {
        const person = this.contactList.find(
            c => c.firstName === firstName && c.lastName === lastName
        );

        if (!person) throw "Contact Not Found";

        person.city = newCity;
        console.log("Contact Updated Successfully");
    }

        deleteContact(firstName, lastName) {
        const beforeCount = this.contactList.length;

        this.contactList = this.contactList.filter(
            c => !(c.firstName === firstName && c.lastName === lastName)
        );

        if (beforeCount === this.contactList.length)
            throw "Contact Not Found";

        console.log("Contact Deleted Successfully");
    }

        getContactCount() {
        return this.contactList.reduce(count => count + 1, 0);
    }

        searchByCityOrState(city, state) {
        return this.contactList.filter(
            c => c.city === city || c.state === state
        );
    }

        viewByCity(city) {
        return this.contactList
            .filter(c => c.city === city)
            .map(c => c.toString());
    }

    viewByState(state) {
        return this.contactList
            .filter(c => c.state === state)
            .map(c => c.toString());
    }


        countByCity() {
        return this.contactList.reduce((map, c) => {
            map[c.city] = (map[c.city] || 0) + 1;
            return map;
        }, {});
    }

    countByState() {
        return this.contactList.reduce((map, c) => {
            map[c.state] = (map[c.state] || 0) + 1;
            return map;
        }, {});
    }

        sortByName() {
        return this.contactList.sort((a, b) =>
            a.firstName.localeCompare(b.firstName)
        );
    }
    sortByCity() {
        return this.contactList.sort((a, b) =>
            a.city.localeCompare(b.city)
        );
    }

    sortByState() {
        return this.contactList.sort((a, b) =>
            a.state.localeCompare(b.state)
        );
    }

    sortByZip() {
        return this.contactList.sort((a, b) => a.zip - b.zip);
    }

}