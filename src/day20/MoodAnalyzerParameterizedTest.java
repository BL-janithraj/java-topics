package day20;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class MoodAnalyzerParameterizedTest {

    @ParameterizedTest
    @CsvSource({
            "'I am Sad', SAD",
            "'Very Sad today', SAD",
            "'I am Happy', HAPPY",
            "'Normal Message', HAPPY"
    })
    void analyzeMoodParameterized(String message, String expected) {
        MoodAnalyzer analyzer = new MoodAnalyzer();
        assertEquals(expected, analyzer.analyzeMood(message));
    }
}

