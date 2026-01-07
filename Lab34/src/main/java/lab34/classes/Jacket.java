package lab34.classes;

import lab34.enums.ClothingStyle;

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

    public boolean hasNarrowSleeves() {
        return narrowSleeves;
    }

    public void setNarrowSleeves(boolean narrowSleeves) {
        this.narrowSleeves = narrowSleeves;
    }
}
