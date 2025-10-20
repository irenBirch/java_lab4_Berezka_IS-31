import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Основний клас для виконання логіки лабораторної роботи №3.
 * Використовує створені класи Text, Sentence, Word, Letter.
 */
public class MainApp {

    public static void main(String[] args) {
        // Змінений вхідний текст, щоб продемонструвати обробку пробілів та табуляцій
        String inputText = "Java is powerful\tobject-oriented programming language. " +
                "Java is widely used in the corporate sector, for mobile applications, and web development. " +
                "Is this programming language really that important today? " +
                "All these factors confirm its relevance and power.";

        System.out.println("Заданий текст (з урахуванням табуляцій):\n\"" + inputText + "\"\n");

        try {
            // Створення об'єкту Текст з парсингом
            Text text = new Text(inputText);

            System.out.println("Нормалізований текст (показано, як він був розібраний):\n\"" + text.toString() + "\"\n");

            // Виконання логіки пошуку
            Word resultWord = findUniqueWordInFirstSentence(text);

            if (resultWord != null) {
                System.out.println("Знайдене слово (є в першому реченні, але відсутнє в наступних):");
                System.out.println("-> **" + resultWord.toString() + "**");
            } else {
                System.out.println("Слово, яке є тільки в першому реченні, не знайдено.");
            }
        } catch (IllegalArgumentException e) {
            System.err.println("Виключна ситуація: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Непередбачена помилка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Знаходить перше слово з першого речення, яке відсутнє в усіх наступних реченнях.
     * Логіка аналогічна ЛР №2, але працює з об'єктами Text, Sentence, Word.
     * @param text Об'єкт тексту для аналізу.
     * @return Унікальне слово або null, якщо не знайдено.
     * @throws IllegalArgumentException якщо текст порожній або не містить речень.
     */
    public static Word findUniqueWordInFirstSentence(Text text) throws IllegalArgumentException {
        if (text == null || text.getSentences().isEmpty()) {
            throw new IllegalArgumentException("Текст не може бути порожнім або не містити речень.");
        }

        List<Sentence> sentences = text.getSentences();

        // 1. Отримання слів з першого речення
        List<Word> firstSentenceWords = sentences.get(0).getWords();
        if (firstSentenceWords.isEmpty()) {
            throw new IllegalArgumentException("Перше речення порожнє.");
        }

        // Використовуємо Set для зберігання унікальних слів (Word.equals/hashCode ігнорують регістр)
        Set<Word> wordsInFirstSentence = new HashSet<>(firstSentenceWords);

        // 2. Отримання слів з решти тексту
        Set<Word> wordsInRestOfText = new HashSet<>();
        for (int i = 1; i < sentences.size(); i++) {
            wordsInRestOfText.addAll(sentences.get(i).getWords());
        }

        // 3. Знаходження слів, унікальних для першого речення
        Set<Word> uniqueWords = new HashSet<>(wordsInFirstSentence);
        uniqueWords.removeAll(wordsInRestOfText); // Видаляє слова, що є у наступних реченнях

        // 4. Повернення першого знайденого унікального слова
        return uniqueWords.isEmpty() ? null : uniqueWords.iterator().next();
    }
}