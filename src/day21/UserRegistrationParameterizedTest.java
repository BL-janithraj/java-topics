package day21;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Assertions;

public class UserRegistrationParameterizedTest {

    UserRegistration user = new UserRegistration();

    @ParameterizedTest
    @ValueSource(strings = {
            "abc@yahoo.com",
            "abc-100@yahoo.com",
            "abc.100@yahoo.com",
            "abc111@abc.com",
            "abc-100@abc.net",
            "abc.100@abc.com.au",
            "abc@1.com",
            "abc@gmail.com.com",
            "abc+100@gmail.com"
    })
    void givenEmails_WhenValid_ShouldReturnTrue(String email) throws Exception {
        Assertions.assertTrue(user.validateEmail(email));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "abc",
            "abc@",
            "abc@.com",
            "abc@com",
            "abc@.com.com"
    })
    void givenEmails_WhenInvalid_ShouldThrowException(String email) {
        Assertions.assertThrows(UserRegistrationException.class,
                () -> user.validateEmail(email));
    }
}

