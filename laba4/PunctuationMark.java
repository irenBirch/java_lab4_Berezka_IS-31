/**
 * Клас, що представляє розділовий знак.
 * Імплементує Component для уніфікації в Реченні.
 */
public class PunctuationMark {
    private final String mark;

    public PunctuationMark(String mark) {
        this.mark = mark;
    }

    public String getMark() {
        return mark;
    }

    @Override
    public String toString() {
        return mark;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PunctuationMark that = (PunctuationMark) o;
        return mark.equals(that.mark);
    }

    @Override
    public int hashCode() {
        return mark.hashCode();
    }
}
