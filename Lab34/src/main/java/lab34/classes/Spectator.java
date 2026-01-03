package lab34.classes;

import java.util.Objects;

import lab34.records.Location;

public class Spectator extends Korotyshka {
    private int curiosityLevel;
    private boolean willingToMove;
    private static int counter = 0;

    public Spectator(Location location) {
        super("Наблюдатель " + ++counter);
        this.setLocation(location);
        this.curiosityLevel = 1;
        this.willingToMove = true;
    }

    public int getCuriosityLevel() {
        return curiosityLevel;
    }

    public boolean isWillingToMove() {
        return willingToMove;
    }

    public void watchConflict(Conflict conflict) {
        System.out.println(this.getName() + " наблюдает за конфликтом между " + conflict.getParticipants().get(0) + " и " + conflict.getParticipants().get(1) + ".");
        curiosityLevel++;
    }

    public void refuseToDisperse() {
        willingToMove = false;
        System.out.println(this.getName() + " отказался расходиться.");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), curiosityLevel, willingToMove);
    }
}
