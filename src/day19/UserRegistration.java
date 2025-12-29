package day19;

import java.util.Scanner;

public class UserRegistration {

    // UC1: First Name
    public static boolean validateFirstName(String firstName) {
        return firstName.matches("^[A-Z][a-z]{2,}$");
    }

    // UC2: Last Name
    public static boolean validateLastName(String lastName) {
        return lastName.matches("^[A-Z][a-z]{2,}$");
    }

    // UC3 & UC9: Email
    public static boolean validateEmail(String email) {
        return email.matches("^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)?@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?$");
    }

    // UC4: Mobile Number
    public static boolean validateMobile(String mobile) {
        return mobile.matches("^[0-9]{2}\\s[6-9][0-9]{9}$");
    }

    // UC5–UC8: Password
    public static boolean validatePassword(String password) {
        return password.matches("^(?=.*[A-Z])(?=.*[0-9])(?=(?:.*[^a-zA-Z0-9]){1}).{8,}$");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Name:");
        String firstName = sc.nextLine();
        System.out.println(validateFirstName(firstName) ? "Valid First Name" : "Invalid First Name");

        System.out.println("Enter Last Name:");
        String lastName = sc.nextLine();
        System.out.println(validateLastName(lastName) ? "Valid Last Name" : "Invalid Last Name");

        System.out.println("Enter Email:");
        String email = sc.nextLine();
        System.out.println(validateEmail(email) ? "Valid Email" : "Invalid Email");

        System.out.println("Enter Mobile Number (91 XXXXXXXXXX):");
        String mobile = sc.nextLine();
        System.out.println(validateMobile(mobile) ? "Valid Mobile Number" : "Invalid Mobile Number");

        System.out.println("Enter Password:");
        String password = sc.nextLine();
        System.out.println(validatePassword(password) ? "Valid Password" : "Invalid Password");

        sc.close();
    }
}

