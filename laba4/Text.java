import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Клас, що представляє Текст. Складається з масиву (List) Речень (композиція).
 */
public class Text {
    // Паттерн для розділення тексту на речення (по крапці, знаку оклику або питанню)
    private static final Pattern SENTENCE_SPLIT_PATTERN = Pattern.compile("(?<=[.?!])\\s*");

    private final List<Sentence> sentences;

    /**
     * Конструктор для парсингу вхідного рядка в об'єкти Sentence.
     * @param textString Вхідний рядок тексту.
     */
    public Text(String textString) {
        this.sentences = parseText(textString);
    }

    // Приватний метод для парсингу рядка тексту
    private List<Sentence> parseText(String textString) {
        // 1. Заміна послідовності табуляцій та пробілів на один пробіл
        String normalizedText = textString.replaceAll("[\\t\\s]+", " ").trim();

        // 2. Розділення на рядки, що схожі на речення
        String[] sentenceStrings = SENTENCE_SPLIT_PATTERN.split(normalizedText);

        // 3. Створення об'єктів Sentence
        return Arrays.stream(sentenceStrings)
                .filter(s -> !s.trim().isEmpty())
                .map(Sentence::new)
                .collect(Collectors.toList());
    }

    /**
     * Повертає список речень.
     */
    public List<Sentence> getSentences() {
        return sentences;
    }

    @Override
    public String toString() {
        // Збираємо речення в рядок, додаючи один пробіл між ними, якщо він потрібен.
        return sentences.stream()
                .map(Sentence::toString)
                .collect(Collectors.joining(" "));
    }
}