package Day23;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

public class UserRegistrationTest {

    UserRegistration user = new UserRegistration();

    // UC10 – Happy Test
    @Test
    public void givenValidFirstName_ShouldReturnTrue() throws Exception {
        Assert.assertTrue(user.validateFirstName("Raj"));
    }

    // UC10 – Sad Test
    @Test(expected = UserRegistrationException.class)
    public void givenInvalidFirstName_ShouldThrowException() throws Exception {
        user.validateFirstName("ra");
    }

    // UC10 – Happy Email
    @Test
    public void givenValidEmail_ShouldReturnTrue() throws Exception {
        Assert.assertTrue(user.validateEmail("abc.xyz@bl.co.in"));
    }
}

