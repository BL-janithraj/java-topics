package day20;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MoodAnalyzerTest {

    @Test
    void givenSadMessage_ShouldReturnSad() {
        MoodAnalyzer analyzer = new MoodAnalyzer();
        assertEquals("SAD", analyzer.analyzeMood("I am Sad"));
    }

    @Test
    void givenHappyMessage_ShouldReturnHappy() {
        MoodAnalyzer analyzer = new MoodAnalyzer();
        assertEquals("HAPPY", analyzer.analyzeMood("I am Happy"));
    }

    @Test
    void givenNullMessage_ShouldReturnHappy() {
        MoodAnalyzer analyzer = new MoodAnalyzer();
        assertEquals("HAPPY", analyzer.analyzeMood(null));
    }
}

