package lab34.enums;

public enum ClothingStyle {
    MODERN,
    CLASSIC,
    CASUAL,
    OLD_FASHIONED;

    @Override
    public String toString() {
        return switch (this) {
            case MODERN -> "самая последняя мода";
            case CLASSIC -> "классический";
            case CASUAL -> "повседневный";
            case OLD_FASHIONED -> "старомодный";
        };
    }
}
