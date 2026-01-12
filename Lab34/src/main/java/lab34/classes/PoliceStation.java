package lab34.classes;

import lab34.exceptions.IllegalArrestException;
import lab34.exceptions.RoomLockedException;
import lab34.records.ArrestInfo;

import java.util.ArrayList;
import java.util.Objects;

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

    public void processArrest(ArrestInfo info) throws IllegalArrestException {
        if (info.totalArrestDays() > 7) {
            throw new IllegalArrestException("Необоснованно большое количество дней ареста", info);
        }
        System.out.println(
                "В отделении милиции по адресу "
                        + address
                        + " обработали арест: "
                        + info.arrestedKorotyshka()
                        + " на "
                        + info.totalArrestDays()
                        + " суток.");
        try {
            kholodilnik.confine(info.arrestedKorotyshka());
        } catch (RoomLockedException e) {
            System.out.println(e.getMessage());
            kholodilnik.unlock();
            System.out.println(
                    "Сапожкин достаёт ключ из своего кармана и " + "отпирает холодильник");
            try {
                kholodilnik.confine(info.arrestedKorotyshka());
            } catch (RoomLockedException e1) {
                throw new AssertionError(kholodilnik.getNickname() + " не может быть заперт", e1);
            }
        }
        System.out.println("Сапожкин запирает холодильник");
        kholodilnik.lock();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PoliceStation that = (PoliceStation) o;
        return Objects.equals(address, that.address) &&
               Objects.equals(officers, that.officers) &&
               Objects.equals(kholodilnik, that.kholodilnik) &&
               Objects.equals(cabinet, that.cabinet) &&
               Objects.equals(cafeteria, that.cafeteria);
    }

    @Override
    public int hashCode() {
        return Objects.hash(address, officers, kholodilnik, cabinet, cafeteria);
    }
}
