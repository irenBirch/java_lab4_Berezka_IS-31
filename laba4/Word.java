import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Клас, що представляє слово. Складається з масиву (List) Літер (композиція).
 */
public class Word {
    private final List<Letter> letters;

    /**
     * Конструктор для створення Слова з рядка.
     * @param wordString Вхідний рядок, що є словом.
     */
    public Word(String wordString) {
        // Парсинг рядка на Літери
        this.letters = new ArrayList<>();
        for (char c : wordString.toCharArray()) {
            this.letters.add(new Letter(c));
        }
    }

    /**
     * Приватний конструктор для створення Слова з існуючого списку Літер (для внутрішніх операцій).
     */
    private Word(List<Letter> letters) {
        this.letters = letters;
    }

    /**
     * Повертає список Літер.
     */
    public List<Letter> getLetters() {
        return letters;
    }

    /**
     * Перетворює слово на верхній регістр, створюючи новий об'єкт Word.
     * @return Нове Слово у верхньому регістрі.
     */
    public Word toUpperCase() {
        List<Letter> upperLetters = letters.stream()
                .map(Letter::toUpperCase)
                .collect(Collectors.toList());
        return new Word(upperLetters);
    }

    /**
     * Перетворює слово на нижній регістр, створюючи новий об'єкт Word.
     * @return Нове Слово у нижньому регістрі.
     */
    public Word toLowerCase() {
        List<Letter> lowerLetters = letters.stream()
                .map(Letter::toLowerCase)
                .collect(Collectors.toList());
        return new Word(lowerLetters);
    }

    @Override
    public String toString() {
        return letters.stream()
                .map(Letter::toString)
                .collect(Collectors.joining());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Word word = (Word) o;
        // Порівнюємо слова без урахування регістру для логіки пошуку унікальності
        return this.toString().equalsIgnoreCase(word.toString());
    }

    @Override
    public int hashCode() {
        // Хеш-код на основі нижнього регістру для коректного порівняння у Set
        return this.toString().toLowerCase().hashCode();
    }
}