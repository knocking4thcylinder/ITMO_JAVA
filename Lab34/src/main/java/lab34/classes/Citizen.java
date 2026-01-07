package lab34.classes;

import java.util.Objects;

public class Citizen extends Korotyshka {
    private boolean aggressive;
    private int temperLevel;

    public Citizen(String name) {
        super(name);
        this.aggressive = false;
        this.temperLevel = 0;
    }

    public boolean isAggressive() {
        return aggressive;
    }

    public int getTemperLevel() {
        return temperLevel;
    }

    public void increaseTemper() {
        temperLevel++;
        if (temperLevel >= 3) {
            aggressive = true;
        }
    }

    public void hit(Korotyshka other, String bodyPart) {
        System.out.println(this.getName() + " ударил кулаком " + other.getName() + " по " + bodyPart + ".");
        other.setEmotionalState(lab34.enums.EmotionalState.ANGRY);
        increaseTemper();
    }

    public void giveBruise(Korotyshka other, String location) {
        System.out.println(this.getName() + " подставил синяк под глазом " + other.getName() + ".");
        other.setEmotionalState(lab34.enums.EmotionalState.ANGRY);
        increaseTemper();
    }

    public void bite(Policeman policeman) {
        System.out.println(this.getName() + " укусил милиционера " + policeman.getName() + " за руку.");
        policeman.getBitten();
        increaseTemper();
    }

    public boolean tryToEscape() {
        System.out.println(this.getName() + " попытался вырваться.");
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), aggressive, temperLevel);
    }
}
