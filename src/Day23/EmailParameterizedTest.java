package Day23;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class EmailParameterizedTest {

    private String email;
    private boolean expectedResult;
    private static UserRegistration user = new UserRegistration();

    public EmailParameterizedTest(String email, boolean expectedResult) {
        this.email = email;
        this.expectedResult = expectedResult;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"abc@yahoo.com", true},
                {"abc-100@yahoo.com", true},
                {"abc.100@yahoo.com", true},
                {"abc111@abc.com", true},
                {"abc@.com.my", false},
                {"abc123@gmail.a", false},
                {"abc@abc@gmail.com", false}
        });
    }

    @Test
    public void givenEmail_WhenValidated_ShouldReturnExpectedResult() {
        try {
            boolean result = user.validateEmail(email);
            Assert.assertEquals(expectedResult, result);
        } catch (UserRegistrationException e) {
            Assert.assertFalse(expectedResult);
        }
    }
}

