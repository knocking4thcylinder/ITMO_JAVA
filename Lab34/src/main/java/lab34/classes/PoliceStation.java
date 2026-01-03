package lab34.classes;

import java.util.ArrayList;
import java.util.Objects;

import lab34.records.ArrestInfo;

public class PoliceStation {
    private String address;
    private ArrayList<Policeman> officers;
    private Kholodilnik kholodilnik;
    private Cabinet cabinet;
    private Cafeteria cafeteria;

    public PoliceStation(String address) {
        this.address = address;
        this.officers = new ArrayList<>();
        this.kholodilnik = new Kholodilnik();
        this.cabinet = new Cabinet();
        this.cafeteria = new Cafeteria("Столовая");
    }

    public Kholodilnik getKholodilnik() {
        return kholodilnik;
    }

    public Cabinet getCabinet() {
        return cabinet;
    }

    public Cafeteria getCafeteria() {
        return cafeteria;
    }

    public void addOfficer(Policeman officer) {
        officers.add(officer);
    }

    public void processArrest(ArrestInfo info) {
        System.out.println("В отделении милиции по адресу " + address + " обработали арест: " + info.arrestedKorotyshka() + " на " + info.totalArrestDays() + " суток.");
        kholodilnik.confine(info.arrestedKorotyshka());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PoliceStation that = (PoliceStation) o;
        return Objects.equals(address, that.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(address);
    }
}
