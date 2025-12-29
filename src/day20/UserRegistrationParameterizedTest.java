package day20;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class UserRegistrationParameterizedTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "abc@yahoo.com",
            "abc-100@yahoo.com",
            "abc.100@yahoo.com",
            "abc@gmail.com",
            "abc+100@gmail.com"
    })
    void validEmails_ShouldReturnTrue(String email) {
        assertTrue(UserRegistration.validateEmail(email));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "abc",
            ".abc@abc.com",
            "abc..2002@gmail.com",
            "abc@gmail.com.1a",
            "abc@abc@gmail.com"
    })
    void invalidEmails_ShouldReturnFalse(String email) {
        assertFalse(UserRegistration.validateEmail(email));
    }
}

