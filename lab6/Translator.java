import java.util.HashMap;
import java.util.Map;

public class Translator {
    private Map<String, String> dictionary;

    public Translator() {
        this.dictionary = new HashMap<>();
    }

    public void addWord(String englishWord, String ukrainianWord) {
        if (englishWord != null && ukrainianWord != null) {
            dictionary.put(englishWord.trim().toLowerCase(), ukrainianWord.trim().toLowerCase());
        }
    }

    public String translatePhrase(String phrase) {
        if (phrase == null || phrase.trim().isEmpty()) {
            return "";
        }

        String[] words = phrase.trim().split("\\s+");
        StringBuilder translatedResult = new StringBuilder();

        for (String word : words) {
            String punctuation = "";
            String cleanWord = word;

            if (word.matches(".*[.,!?;:]$")) {
                punctuation = word.substring(word.length() - 1);
                cleanWord = word.substring(0, word.length() - 1);
            }

            String translatedWord = dictionary.get(cleanWord.toLowerCase());

            if (translatedWord != null) {
                translatedResult.append(translatedWord);
            } else {
                translatedResult.append("[").append(cleanWord).append("]");
            }

            translatedResult.append(punctuation).append(" ");
        }

        return translatedResult.toString().trim();
    }
}
