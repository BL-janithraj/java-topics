package day21;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UserRegistrationTest {

    UserRegistration user = new UserRegistration();

    @Test
    void givenFirstName_WhenValid_ShouldReturnTrue() throws Exception {
        Assertions.assertTrue(user.validateFirstName("Janith"));
    }

    @Test
    void givenFirstName_WhenInvalid_ShouldThrowException() {
        Assertions.assertThrows(UserRegistrationException.class,
                () -> user.validateFirstName("ja"));
    }

    @Test
    void givenLastName_WhenValid_ShouldReturnTrue() throws Exception {
        Assertions.assertTrue(user.validateLastName("Raj"));
    }

    @Test
    void givenLastName_WhenInvalid_ShouldThrowException() {
        Assertions.assertThrows(UserRegistrationException.class,
                () -> user.validateLastName("r"));
    }

    @Test
    void givenEmail_WhenValid_ShouldReturnTrue() throws Exception {
        Assertions.assertTrue(user.validateEmail("abc.xyz@bl.co.in"));
    }

    @Test
    void givenEmail_WhenInvalid_ShouldThrowException() {
        Assertions.assertThrows(UserRegistrationException.class,
                () -> user.validateEmail("abc@.com"));
    }

    @Test
    void givenMobile_WhenValid_ShouldReturnTrue() throws Exception {
        Assertions.assertTrue(user.validateMobile("91 9919819801"));
    }

    @Test
    void givenMobile_WhenInvalid_ShouldThrowException() {
        Assertions.assertThrows(UserRegistrationException.class,
                () -> user.validateMobile("919919819801"));
    }

    @Test
    void givenPassword_WhenValid_ShouldReturnTrue() throws Exception {
        Assertions.assertTrue(user.validatePassword("Abc@1234"));
    }

    @Test
    void givenPassword_WhenInvalid_ShouldThrowException() {
        Assertions.assertThrows(UserRegistrationException.class,
                () -> user.validatePassword("abc123"));
    }
}

