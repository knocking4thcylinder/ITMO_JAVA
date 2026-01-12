package lab34.classes;

import java.util.ArrayList;
import java.util.Objects;

public class Conscience {
    private int guiltLevel;
    private boolean active;
    private ArrayList<String> accusations;

    public Conscience() {
        this.guiltLevel = 0;
        this.active = false;
        this.accusations = new ArrayList<>();
    }

    public int getGuiltLevel() {
        return guiltLevel;
    }

    public boolean isActive() {
        return active;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    public void torment(Policeman policeman) {
        if (active) {
            guiltLevel++;
            System.out.println("Совесть начала донимать " + policeman.getName() + ".");
            causeInsomnia();
        }
    }

    public void addAccusation(String accusation) {
        accusations.add(accusation);
    }

    public void argue(String argument) {
        System.out.println("Совесть: " + argument);
    }

    public void causeInsomnia() {
        System.out.println("Начала донимать совесть, не давая уснуть.");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Conscience that = (Conscience) o;
        return guiltLevel == that.guiltLevel && active == that.active && Objects.equals(accusations, that.accusations);
    }

    @Override
    public int hashCode() {
        return Objects.hash(guiltLevel, active, accusations);
    }

    @Override
    public String toString() {
        return "Совесть (активна: " + active + ", уровень вины: " + guiltLevel + ")";
    }
}

