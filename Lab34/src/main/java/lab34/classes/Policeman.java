package lab34.classes;

import lab34.enums.EmotionalState;
import lab34.records.ArrestInfo;
import lab34.records.InjuryDetails;
import lab34.records.Location;

import java.util.ArrayList;
import java.util.Objects;

public class Policeman extends Korotyshka {

    private String badge;
    private boolean onDuty;
    private ArrayList<Korotyshka> detained;
    private Conscience conscience;

    public Policeman(String name, String badge) {
        super(name);
        this.badge = badge;
        this.onDuty = true;
        this.detained = new ArrayList<>();
        this.conscience = new Conscience();
    }

    public String getBadge() {
        return badge;
    }

    public boolean isOnDuty() {
        return onDuty;
    }

    public void setOnDuty(boolean onDuty) {
        this.onDuty = onDuty;
    }

    public Conscience getConscience() {
        return conscience;
    }

    public ArrayList<Korotyshka> getDetained() {
        return detained;
    }

    public void askToDisperse(Crowd crowd) {
        System.out.println(this.getName() + " попросил всех разойтись");
        int initialCrowdSize = crowd.getSize();
        ArrayList<Spectator> spectators = crowd.getSpectators();
        for (int i = 0; i < crowd.getSize(); i++) {
            if (spectators.get(i).getCuriosityLevel() > 0.5) {
                spectators.get(i).refuseToDisperse();
            } else {
                spectators.get(i--).agreeToDisperse(crowd);
            }
        }
        if (crowd.getSize() == 0) {
            System.out.println("Толпа разошлась полностью");
        } else if (crowd.getSize() < initialCrowdSize) {
            System.out.println("Толпа разошлась частично");
        } else {
            System.out.println("Толпа отказалась расходиться");
        }
    }

    public void grab(Korotyshka troublemaker) {
        System.out.println(
                this.getName()
                        + " схватил за шиворот "
                        + troublemaker.getName()
                        + " и потащил в отделение милиции.");
        detained.add(troublemaker);
    }

    public void drag(Korotyshka person, Location destination) {
        System.out.println(
                this.getName() + " потащил " + person.getName() + " в " + destination + ".");
    }

    public ArrestInfo arrest(Korotyshka person, ArrayList<InjuryDetails> offenses) {
        int totalDays = 0;
        for (InjuryDetails injury : offenses) {
            int days = injury.injuryType().getArrestDays();
            totalDays += days;
            if (days == 0) {
                System.out.println("За " + injury.injuryDescription() + " не полагается ареста.");
            } else {
                System.out.println("За " + injury.injuryDescription() + " полагается " + days + " суток ареста.");
            }
        }
        ArrestInfo arrestInfo = new ArrestInfo(person, totalDays, offenses);
        person.setInCustody(true);
        detained.add(person);
        System.out.println(
                this.getName() + " арестовал " + person.getName() + " на " + totalDays + " суток.");
        return arrestInfo;
    }

    public void release(Korotyshka person) {
        detained.remove(person);
        person.setInCustody(false);
        System.out.println(this.getName() + " освободил " + person.getName() + ".");
    }

    public void getBitten() {
        System.out.println(this.getName() + " был укушен.");
    }

    public void getAngry() {
        this.setEmotionalState(EmotionalState.ANGRY);
        System.out.println(this.getName() + " очень рассердился.");
    }

    public void goHome() {
        this.setOnDuty(false);
        System.out.println(this.getName() + " пошел домой.");
    }

    public void sleep() {
        System.out.println(this.getName() + " лег спать.");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return super.equals(o) && Objects.equals(badge, ((Policeman) o).badge);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), badge);
    }

    @Override
    public String toString() {
        StringBuilder injuriesStr = new StringBuilder();
        if (getInjuries().isEmpty()) {
            injuriesStr.append("Нет травм");
        } else {
            injuriesStr.append("Травмы: ");
            for (int i = 0; i < getInjuries().size(); i++) {
                if (i > 0) injuriesStr.append(", ");
                injuriesStr.append(getInjuries().get(i).injuryDescription());
            }
        }
        return ("Полицейский по имени "
                + getName()
                + ", номер значка "
                + getBadge()
                + "\n"
                + (this.isOnDuty() ? "На службе\n" : "Не на службе\n")
                + "Арестовал "
                + this.getDetained().toString()
                + injuriesStr.toString()
                + "\n"
                + "Состояние сознания: "
                + this.getConscience().toString()
                + "\n");
    }
}
