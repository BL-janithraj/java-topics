package Day23;

import java.util.regex.Pattern;

public class UserRegistration {

    // Regex Patterns
    private static final String NAME_REGEX = "^[A-Z][a-z]{2,}$";
    private static final String EMAIL_REGEX =
            "^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)?@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?$";
    private static final String MOBILE_REGEX = "^[0-9]{2}\\s[0-9]{10}$";
    private static final String PASSWORD_REGEX =
            "^(?=.*[A-Z])(?=.*[0-9])(?=[^!@#$%^&*]*[!@#$%^&*][^!@#$%^&*]*$).{8,}$";

    // Lambda expressions
    UserValidation firstNameValidator = input -> Pattern.matches(NAME_REGEX, input);
    UserValidation lastNameValidator  = input -> Pattern.matches(NAME_REGEX, input);
    UserValidation emailValidator     = input -> Pattern.matches(EMAIL_REGEX, input);
    UserValidation mobileValidator    = input -> Pattern.matches(MOBILE_REGEX, input);
    UserValidation passwordValidator  = input -> Pattern.matches(PASSWORD_REGEX, input);

    public boolean validateFirstName(String firstName) throws UserRegistrationException {
        if (!firstNameValidator.validate(firstName))
            throw new UserRegistrationException(
                    UserRegistrationException.ExceptionType.INVALID_FIRST_NAME,
                    "Invalid First Name");
        return true;
    }

    public boolean validateLastName(String lastName) throws UserRegistrationException {
        if (!lastNameValidator.validate(lastName))
            throw new UserRegistrationException(
                    UserRegistrationException.ExceptionType.INVALID_LAST_NAME,
                    "Invalid Last Name");
        return true;
    }

    public boolean validateEmail(String email) throws UserRegistrationException {
        if (!emailValidator.validate(email))
            throw new UserRegistrationException(
                    UserRegistrationException.ExceptionType.INVALID_EMAIL,
                    "Invalid Email");
        return true;
    }

    public boolean validateMobile(String mobile) throws UserRegistrationException {
        if (!mobileValidator.validate(mobile))
            throw new UserRegistrationException(
                    UserRegistrationException.ExceptionType.INVALID_MOBILE,
                    "Invalid Mobile Number");
        return true;
    }

    public boolean validatePassword(String password) throws UserRegistrationException {
        if (!passwordValidator.validate(password))
            throw new UserRegistrationException(
                    UserRegistrationException.ExceptionType.INVALID_PASSWORD,
                    "Invalid Password");
        return true;
    }
}

