package day20;

public class UserRegistration {

    public static boolean validateFirstName(String name) {
        return name.matches("^[A-Z][a-z]{2,}$");
    }

    public static boolean validateEmail(String email) {
        return email.matches(
                "^(?!\\.)(?!.*\\.\\.)([a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)*)@" +
                        "([a-zA-Z0-9]+\\.)+[a-zA-Z]{2,}$"
        );
    }
}

