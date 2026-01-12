package lab34.classes;

import lab34.enums.ClothingStyle;
import java.util.Objects;

public class Jacket extends Clothing {
    private boolean narrowSleeves;

    public Jacket(String color, ClothingStyle style, boolean narrowSleeves) {
        super("Пиджак", color, style);
        this.narrowSleeves = narrowSleeves;
    }

    @Override
    public boolean isNarrow() {
        return narrowSleeves;
    }

    @Override
    public boolean isWide() {
        return false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Jacket jacket = (Jacket) o;
        return narrowSleeves == jacket.narrowSleeves;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), narrowSleeves);
    }

    @Override
    public String toString() {
        return super.toString() + " (рукава: " + (narrowSleeves ? "узкие" : "широкие") + ")";
    }
}
