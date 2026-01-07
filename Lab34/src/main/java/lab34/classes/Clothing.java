package lab34.classes;

import lab34.enums.ClothingStyle;
import lab34.interfaces.Wearable;

import java.util.Objects;

public abstract class Clothing implements Wearable {
    private String type;
    private String color;
    private ClothingStyle style;

    public Clothing(String type, String color, ClothingStyle style) {
        this.type = type;
        this.color = color;
        this.style = style;
    }

    public String getType() {
        return this.type;
    }

    public String getColor() {
        return this.color;
    }

    public ClothingStyle getStyle() {
        return this.style;
    }

    public abstract boolean isNarrow();

    public abstract boolean isWide();

    @Override
    public void wear(Korotyshka wearer) {
        System.out.println(wearer.getName() + " надел " + this.toString());
    }

    @Override
    public void takeOff(Korotyshka wearer) {
        System.out.println(wearer.getName() + " снял " + this.toString());
    }

    @Override
    public boolean isFashionable() {
        return style == ClothingStyle.MODERN;
    }

    @Override
    public String toString() {
        return style + " " + type + " " + color;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Clothing clothing = (Clothing) o;
        return Objects.equals(type, clothing.type) && Objects.equals(color, clothing.color) && style == clothing.style;
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, color, style);
    }
}
