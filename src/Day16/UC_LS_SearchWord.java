package Day16;

public class UC_LS_SearchWord {

    static String findSentence(String[] sentences, String word) {
        for (String s : sentences) {
            if (s.contains(word))
                return s;   // early return
        }
        return "Not Found";
    }

    public static void main(String[] args) {
        String[] sentences = {
                "Java is powerful",
                "Data structures are important",
                "Binary search is efficient"
        };

        System.out.println(findSentence(sentences, "Binary"));
    }
}

