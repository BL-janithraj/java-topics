package day13;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class MaxNumberTest {

    // TC 1.1 – Max at 1st position
    @Test
    void givenMaxAtFirstPosition_shouldReturnSame() {
        Integer result = MaxNumber.testMaximum(30, 20, 10);
        assertEquals(30, result);
    }

    // TC 1.2 – Max at 2nd position
    @Test
    void givenMaxAtSecondPosition_shouldReturnSame() {
        Integer result = MaxNumber.testMaximum(10, 30, 20);
        assertEquals(30, result);
    }

    // TC 1.3 – Max at 3rd position
    @Test
    void givenMaxAtThirdPosition_shouldReturnSame() {
        Integer result = MaxNumber.testMaximum(10, 20, 30);
        assertEquals(30, result);
    }

    @Test
    void givenFloats_shouldReturnMax() {
        Float result = MaxGeneric.testMaximum(1.1f, 3.3f, 2.2f);
        assertEquals(3.3f, result);
    }

    @Test
    void givenStrings_shouldReturnMax() {
        String result = MaxGeneric.testMaximum("Apple", "Peach", "Banana");
        assertEquals("Peach", result);
    }
}
