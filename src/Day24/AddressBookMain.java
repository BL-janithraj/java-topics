package Day24;
import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {
        System.out.println("Welcome to Address Book Program");

        Scanner sc = new Scanner(System.in);
        AddressBookSystem system = new AddressBookSystem();

        System.out.print("Enter Address Book Name: ");
        AddressBook addressBook = system.getOrCreateAddressBook(sc.next());

        while (true) {
            System.out.println("\n1.Add 2.Edit 3.Delete 4.SortName 5.SortCity 6.SearchCity 7.CountCity 0.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("First Name: ");
                    String fn = sc.next();
                    System.out.print("Last Name: ");
                    String ln = sc.next();
                    System.out.print("Address: ");
                    String addr = sc.next();
                    System.out.print("City: ");
                    String city = sc.next();
                    System.out.print("State: ");
                    String state = sc.next();
                    System.out.print("Zip: ");
                    String zip = sc.next();
                    System.out.print("Phone: ");
                    String phone = sc.next();
                    System.out.print("Email: ");
                    String email = sc.next();

                    addressBook.addContact(
                            new ContactPerson(fn, ln, addr, city, state, zip, phone, email)
                    );
                }
                case 2 -> {
                    System.out.print("Enter First Name to Edit: ");
                    addressBook.editContact(sc.next(), sc);
                }
                case 3 -> {
                    System.out.print("Enter First Name to Delete: ");
                    addressBook.deleteContact(sc.next());
                }
                case 4 -> addressBook.sortByName();
                case 5 -> addressBook.sortByCity();
                case 6 -> {
                    System.out.print("Enter City or State: ");
                    system.searchPersonByCityOrState(sc.next());
                }
                case 7 -> system.countByCityOrState();
                case 0 -> System.exit(0);
                default -> System.out.println("Invalid Option");
            }
        }
    }
}

