package lab34.classes;

import lab34.enums.ClothingStyle;
import java.util.Objects;

public class Pants extends Clothing {
    private boolean wide;

    public Pants(String color, ClothingStyle style, boolean wide) {
        super("Брюки", color, style);
        this.wide = wide;
    }

    @Override
    public boolean isWide() {
        return wide;
    }

    @Override
    public boolean isNarrow() {
        return !wide;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Pants pants = (Pants) o;
        return wide == pants.wide;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), wide);
    }
}
