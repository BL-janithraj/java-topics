package day21;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MoodAnalyzerTest {

    // TC 1.1
    @Test
    void givenSadMood_ShouldReturnSAD() throws Exception {
        MoodAnalyzer moodAnalyzer = new MoodAnalyzer("I am in Sad Mood");
        String mood = moodAnalyzer.analyseMood();
        Assertions.assertEquals("SAD", mood);
    }

    // TC 1.2
    @Test
    void givenAnyMood_ShouldReturnHAPPY() throws Exception {
        MoodAnalyzer moodAnalyzer = new MoodAnalyzer("I am in Any Mood");
        String mood = moodAnalyzer.analyseMood();
        Assertions.assertEquals("HAPPY", mood);
    }

    // TC 2.1
    @Test
    void givenNullMood_ShouldReturnHAPPY() throws Exception {
        MoodAnalyzer moodAnalyzer = new MoodAnalyzer(null);
        String mood = moodAnalyzer.analyseMood();
        Assertions.assertEquals("HAPPY", mood);
    }

    // TC 3.1 – NULL Mood Exception
    @Test
    void givenNullMood_ShouldThrowMoodAnalysisException() {
        try {
            MoodAnalyzer moodAnalyzer = new MoodAnalyzer(null);
            moodAnalyzer.analyseMood();
        } catch (MoodAnalysisException e) {
            Assertions.assertEquals(
                    MoodAnalysisException.ExceptionType.NULL_MOOD,
                    e.type);
        }
    }

    // TC 3.2 – EMPTY Mood Exception
    @Test
    void givenEmptyMood_ShouldThrowMoodAnalysisException() {
        try {
            MoodAnalyzer moodAnalyzer = new MoodAnalyzer("");
            moodAnalyzer.analyseMood();
        } catch (MoodAnalysisException e) {
            Assertions.assertEquals(
                    MoodAnalysisException.ExceptionType.EMPTY_MOOD,
                    e.type);
        }
    }
}
