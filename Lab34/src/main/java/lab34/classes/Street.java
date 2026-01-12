package lab34.classes;

import java.util.ArrayList;
import java.util.Objects;

import lab34.enums.TrafficState;

public class Street {
    private String name;
    private TrafficState trafficState;
    private ArrayList<Korotyshka> pedestrians;

    public Street(String name) {
        this.name = name;
        this.trafficState = TrafficState.MOVING;
        this.pedestrians = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public TrafficState getTrafficState() {
        return trafficState;
    }

    public void setTrafficState(TrafficState state) {
        this.trafficState = state;
    }

    public void addPedestrian(Korotyshka person) {
        pedestrians.add(person);
    }

    public void removePedestrian(Korotyshka person) {
        pedestrians.remove(person);
    }

    public void stopTraffic() {
        trafficState = TrafficState.STOPPED;
        System.out.println("Движение транспорта на " + name + " остановилось.");
    }

    public void resumeTraffic() {
        trafficState = TrafficState.MOVING;
        System.out.println("Движение транспорта на " + name + " возобновилось.");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Street street = (Street) o;
        return Objects.equals(name, street.name) &&
               trafficState == street.trafficState &&
               Objects.equals(pedestrians, street.pedestrians);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, trafficState, pedestrians);
    }
}
