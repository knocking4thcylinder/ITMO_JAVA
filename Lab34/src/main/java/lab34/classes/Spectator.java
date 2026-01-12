package lab34.classes;

import lab34.records.Location;

import java.util.Objects;

public class Spectator extends Korotyshka {
    private double curiosityLevel;
    private static int counter = 0;

    public Spectator(Location location) {
        super("Наблюдатель " + ++counter);
        this.setLocation(location);
        this.curiosityLevel = Math.random() * 3d / 4d;
    }

    public double getCuriosityLevel() {
        return curiosityLevel;
    }

    public void watchConflict(Conflict conflict) {
        System.out.println(
                this.getName()
                        + " наблюдает за конфликтом между "
                        + conflict.getParticipants().get(0)
                        + " и "
                        + conflict.getParticipants().get(1)
                        + ".");
        this.curiosityLevel += 0.25;
    }

    public void refuseToDisperse() {
        System.out.println(this.getName() + " отказался расходиться.");
    }

    public void agreeToDisperse(Crowd crowd) {
        System.out.println(this.getName() + " согласился расходиться.");
        crowd.removeSpectator(this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Spectator spectator = (Spectator) o;
        return Double.compare(spectator.curiosityLevel, curiosityLevel) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), curiosityLevel);
    }

    @Override
    public String toString() {
        return getName();
    }
}
