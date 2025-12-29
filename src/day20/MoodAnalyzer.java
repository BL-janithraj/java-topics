package day20;

public class MoodAnalyzer {

    public String analyzeMood(String message) {
        if (message == null || message.isEmpty()) {
            return "HAPPY";
        }
        if (message.toLowerCase().contains("sad")) {
            return "SAD";
        }
        return "HAPPY";
    }
}

