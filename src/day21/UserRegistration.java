package day21;

import java.util.regex.Pattern;

public class UserRegistration {

    // Regex Patterns
    private static final String NAME_REGEX = "^[A-Z][a-z]{2,}$";
    private static final String EMAIL_REGEX =
            "^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)?@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?$";
    private static final String MOBILE_REGEX = "^[0-9]{2}\\s[0-9]{10}$";
    private static final String PASSWORD_REGEX =
            "^(?=.*[A-Z])(?=.*[0-9])(?=(?:.*[^a-zA-Z0-9]){1})[A-Za-z0-9^a-zA-Z0-9]{8,}$";

    // UC1 – First Name
    public boolean validateFirstName(String firstName) throws UserRegistrationException {
        if (!Pattern.matches(NAME_REGEX, firstName))
            throw new UserRegistrationException("Invalid First Name");
        return true;
    }

    // UC2 – Last Name
    public boolean validateLastName(String lastName) throws UserRegistrationException {
        if (!Pattern.matches(NAME_REGEX, lastName))
            throw new UserRegistrationException("Invalid Last Name");
        return true;
    }

    // UC3 & UC9 – Email
    public boolean validateEmail(String email) throws UserRegistrationException {
        if (!Pattern.matches(EMAIL_REGEX, email))
            throw new UserRegistrationException("Invalid Email");
        return true;
    }

    // UC4 – Mobile Number
    public boolean validateMobile(String mobile) throws UserRegistrationException {
        if (!Pattern.matches(MOBILE_REGEX, mobile))
            throw new UserRegistrationException("Invalid Mobile Number");
        return true;
    }

    // UC5–UC8 – Password
    public boolean validatePassword(String password) throws UserRegistrationException {
        if (!Pattern.matches(PASSWORD_REGEX, password))
            throw new UserRegistrationException("Invalid Password");
        return true;
    }
}

