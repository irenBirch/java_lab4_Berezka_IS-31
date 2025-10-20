import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Клас, що представляє речення. Складається з об'єктів Слово та РозділовийЗнак.
 */
public class Sentence {
    // Регулярний вираз для розділення речення на слова та розділові знаки
    // Знаходить послідовність літер (слово) або один чи більше розділових знаків/пробілів
    private static final Pattern COMPONENT_SPLIT_PATTERN = Pattern.compile("(\\w+)|([^\\w\\s]+|\\s+)");

    private final List<Object> components; // Може містити Word або PunctuationMark

    /**
     * Конструктор для парсингу рядка в об'єкти Word та PunctuationMark.
     * @param sentenceString Рядок, що є реченням.
     */
    public Sentence(String sentenceString) {
        this.components = parseSentence(sentenceString);
    }

    // Приватний метод для парсингу рядка речення
    private List<Object> parseSentence(String sentenceString) {
        List<Object> parts = new ArrayList<>();
        Matcher matcher = COMPONENT_SPLIT_PATTERN.matcher(sentenceString);

        while (matcher.find()) {
            if (matcher.group(1) != null) {
                // Знайдено слово (\w+)
                parts.add(new Word(matcher.group(1)));
            } else if (matcher.group(2) != null) {
                // Знайдено розділовий знак або пробіл ([^\\w\\s]+|\\s+)
                String token = matcher.group(2);

                // Заміна послідовності пробілів/табуляцій на один пробіл
                if (token.matches("\\s+")) {
                    // Ігноруємо пробіли, що йдуть перед кінцевим розділовим знаком
                    if (parts.isEmpty() || parts.get(parts.size() - 1) instanceof PunctuationMark) {
                        continue; // Не додаємо початкові/повторні пробіли
                    }
                    parts.add(new PunctuationMark(" ")); // Представляємо пробіл як PunctuationMark
                } else {
                    parts.add(new PunctuationMark(token));
                }
            }
        }
        return parts;
    }

    /**
     * Повертає лише об'єкти Слово з речення.
     * @return Список об'єктів Word.
     */
    public List<Word> getWords() {
        return components.stream()
                .filter(c -> c instanceof Word)
                .map(c -> (Word) c)
                .collect(Collectors.toList());
    }

    @Override
    public String toString() {
        return components.stream()
                .map(Object::toString)
                .collect(Collectors.joining());
    }
}