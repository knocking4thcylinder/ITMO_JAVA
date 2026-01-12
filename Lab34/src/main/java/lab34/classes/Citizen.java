package lab34.classes;

import lab34.records.InjuryDetails;
import lab34.enums.InjuryType;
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

    public void increaseTemperOnInjury(Korotyshka target, InjuryDetails injury) {
        inflictInjury(target, injury);
        increaseTemper();
        target.setEmotionalState(lab34.enums.EmotionalState.ANGRY);
    }

    public boolean tryToEscape() {
        System.out.println(this.getName() + " попытался вырваться.");
        boolean escaped = Math.random() > 0.5;
        if (escaped) {
            System.out.println(this.getName() + " удалось вырваться!");
        } else {
            System.out.println(this.getName() + " не удалось вырваться.");
        }
        return escaped;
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

    @Override
    public String toString() {
        return (
            "Горожанин " +
            this.getName() +
            " находящийся по адресу " +
            this.getLocation().toString()
        );
    }
}
