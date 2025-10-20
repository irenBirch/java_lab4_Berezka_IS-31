/**
 * Клас, що представляє одну літеру в тексті.
 */
public class Letter {
    private final char character;

    public Letter(char character) {
        this.character = character;
    }

    public char getCharacter() {
        return character;
    }

    // Метод для перетворення літери на верхній регістр
    public Letter toUpperCase() {
        return new Letter(Character.toUpperCase(this.character));
    }

    // Метод для перетворення літери на нижній регістр
    public Letter toLowerCase() {
        return new Letter(Character.toLowerCase(this.character));
    }

    @Override
    public String toString() {
        return String.valueOf(character);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Letter letter = (Letter) o;
        return character == letter.character;
    }

    @Override
    public int hashCode() {
        return Character.hashCode(character);
    }
}
