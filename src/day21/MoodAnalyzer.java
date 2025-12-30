package day21;

public class MoodAnalyzer {

    private String message;

    // Default Constructor
    public MoodAnalyzer() {
        this.message = null;
    }

    // Parameterized Constructor
    public MoodAnalyzer(String message) {
        this.message = message;
    }

    // Analyse Mood Method (No Parameters)
    public String analyseMood() throws MoodAnalysisException {

        try {
            if (message == null)
                throw new MoodAnalysisException(
                        MoodAnalysisException.ExceptionType.NULL_MOOD,
                        "Mood is NULL");

            if (message.trim().length() == 0)
                throw new MoodAnalysisException(
                        MoodAnalysisException.ExceptionType.EMPTY_MOOD,
                        "Mood is EMPTY");

            if (message.toLowerCase().contains("sad"))
                return "SAD";
            else
                return "HAPPY";

        } catch (NullPointerException e) {
            return "HAPPY";   // UC2 – TC 2.1
        }
    }
}
