package lab34.classes;

import java.util.ArrayList;
import java.util.Objects;

import lab34.records.Location;

public class Crowd {
    private ArrayList<Spectator> spectators;
    private Location location;
    private boolean blocking;

    public Crowd(Location location) {
        this.location = location;
        this.spectators = new ArrayList<>();
        this.blocking = false;
    }

    public void addSpectator(Spectator spectator) {
        spectators.add(spectator);
        if (spectators.size() > 5) {
            blocking = true;
        }
    }

    public int getSize() {
        return spectators.size();
    }

    public boolean isBlocking() {
        return blocking;
    }

    public boolean disperse() {
        int willingToLeave = 0;
        for (Spectator s : spectators) {
            if (s.isWillingToMove()) {
                willingToLeave++;
            }
        }
        if (willingToLeave == spectators.size()) {
            spectators.clear();
            blocking = false;
            System.out.println("Толпа разошлась.");
            return true;
        }
        System.out.println("Толпа не расходится.");
        return false;
    }

    public void formInstantly() {
        spectators.clear();
        blocking = true;
        System.out.println("Моментально образовалась толпа.");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Crowd crowd = (Crowd) o;
        return blocking == crowd.blocking && Objects.equals(spectators, crowd.spectators) && Objects.equals(location, crowd.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(spectators, location, blocking);
    }
}
