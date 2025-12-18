package Core_Java;

class Address implements Cloneable {
    String city;

    Address(String city) {
        this.city = city;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

class Person implements Cloneable {
    String name;
    Address address;
    Person (String name, Address address) {
        this.name = name;
        this.address = address;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        Person p1 = (Person) super.clone();
        p1.address = (Address) address.clone();
        return super.clone();
    }
}


public class DeppCloningProgram {
    public static void main(String[] args) {

        Address ad =  new Address("london");
        Person p1  = new Person("janith", ad);
        System.out.println(p1);
        ad.city = "chennai";
        Person p2 = new Person("vinith", ad);
        System.out.println(p2);


    }
}
