package lab34.classes;

import lab34.enums.ClothingStyle;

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

    public void setWide(boolean wide) {
        this.wide = wide;
    }
}
