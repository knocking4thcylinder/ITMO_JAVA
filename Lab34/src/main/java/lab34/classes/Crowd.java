package lab34.classes;

import lab34.records.Location;

import java.util.ArrayList;
import java.util.Objects;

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
        this.spectators.add(spectator);
        if (spectators.size() > 5) {
            this.blocking = true;
        }
    }

    public void removeSpectator(Spectator spectator) {
        this.spectators.remove(spectator);
    }

    public int getSize() {
        return this.spectators.size();
    }

    public ArrayList<Spectator> getSpectators() {
        return this.spectators;
    }

    public boolean isBlocking() {
        return this.blocking;
    }

    public void formInstantly() {
        blocking = true;
        System.out.println("Моментально образовалась толпа.");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Crowd crowd = (Crowd) o;
        return blocking == crowd.blocking
                && Objects.equals(spectators, crowd.spectators)
                && Objects.equals(location, crowd.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(spectators, location, blocking);
    }
}
