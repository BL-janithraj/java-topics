class Contact {
    constructor(firstName, lastName, address, city, state, zip, phone, email) {

        const nameRegex = /^[A-Z][a-z]{2,}$/;
        const addressRegex = /^[A-Za-z\s]{4,}$/;
        const zipRegex = /^[1-9][0-9]{5}$/;
        const phoneRegex = /^[6-9][0-9]{9}$/;
        const emailRegex =
            /^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)?@[a-zA-Z0-9]+(\.[a-zA-Z]{2,})+$/;

        if (!nameRegex.test(firstName)) throw "Invalid First Name";
        if (!nameRegex.test(lastName)) throw "Invalid Last Name";
        if (!addressRegex.test(address)) throw "Invalid Address";
        if (!addressRegex.test(city)) throw "Invalid City";
        if (!addressRegex.test(state)) throw "Invalid State";
        if (!zipRegex.test(zip)) throw "Invalid Zip Code";
        if (!phoneRegex.test(phone)) throw "Invalid Phone Number";
        if (!emailRegex.test(email)) throw "Invalid Email";

        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phone = phone;
        this.email = email;
    }

    toString() {
        return `${this.firstName} ${this.lastName}, ${this.city}, ${this.state}, ${this.zip}`;
    }

}
