package lab34.classes;

import java.util.ArrayList;
import java.util.Objects;

public class Room {
    private String roomName;
    private String nickname;
    private boolean locked;
    private ArrayList<Korotyshka> occupants;
    private int temperature;

    public Room(String roomName, String nickname) {
        this.roomName = roomName;
        this.nickname = nickname;
        this.locked = false;
        this.occupants = new ArrayList<>();
        this.temperature = 20;
    }

    public String getRoomName() {
        return roomName;
    }

    public String getNickname() {
        return nickname;
    }

    public boolean isLocked() {
        return locked;
    }

    public void lock() {
        this.locked = true;
    }

    public void unlock() {
        this.locked = false;
    }

    public void addOccupant(Korotyshka person) {
        occupants.add(person);
    }

    public void removeOccupant(Korotyshka person) {
        occupants.remove(person);
    }

    public ArrayList<Korotyshka> getOccupants() {
        return occupants;
    }

    public int getTemperature() {
        return temperature;
    }

    @Override
    public String toString() {
        return roomName + " (\"" + nickname + "\")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return locked == room.locked &&
               temperature == room.temperature &&
               Objects.equals(roomName, room.roomName) &&
               Objects.equals(nickname, room.nickname) &&
               Objects.equals(occupants, room.occupants);
    }

    @Override
    public int hashCode() {
        return Objects.hash(roomName, nickname, locked, temperature, occupants);
    }
}
