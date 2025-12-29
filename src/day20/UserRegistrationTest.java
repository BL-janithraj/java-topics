package day20;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class UserRegistrationTest {

    @Test
    void givenValidFirstName_ShouldReturnTrue() {
        assertTrue(UserRegistration.validateFirstName("Raj"));
    }

    @Test
    void givenInvalidFirstName_ShouldReturnFalse() {
        assertFalse(UserRegistration.validateFirstName("raj"));
    }

    @Test
    void givenValidEmail_ShouldReturnTrue() {
        assertTrue(UserRegistration.validateEmail("abc@gmail.com"));
    }

    @Test
    void givenInvalidEmail_ShouldReturnFalse() {
        assertFalse(UserRegistration.validateEmail("abc@gmail"));
    }
}

