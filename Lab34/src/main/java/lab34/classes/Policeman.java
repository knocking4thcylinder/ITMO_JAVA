package lab34.classes;

import java.util.ArrayList;
import java.util.Objects;

import lab34.enums.EmotionalState;
import lab34.records.ArrestInfo;
import lab34.records.InjuryDetails;
import lab34.records.Location;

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

    public void askToDisperse() {
        System.out.println(this.getName() + " попросил всех разойтись, но никто не расходился.");
    }

    public void grab(Korotyshka troublemaker) {
        System.out.println(this.getName() + " схватил за шиворот " + troublemaker.getName() + " и потащил в отделение милиции.");
        detained.add(troublemaker);
    }

    public void drag(Korotyshka person, Location destination) {
        System.out.println(this.getName() + " потащил " + person.getName() + " в " + destination + ".");
    }

    public ArrestInfo arrest(Korotyshka person, int days) {
        ArrayList<InjuryDetails> offenses = person.getInjuries();
        int totalDays = days;
        for (InjuryDetails injury : offenses) {
            totalDays += injury.injuryType().getArrestDays();
        }
        ArrestInfo arrestInfo = new ArrestInfo(person, totalDays, offenses);
        person.setInCustody(true);
        detained.add(person);
        System.out.println(this.getName() + " арестовал " + person.getName() + " на " + totalDays + " суток.");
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
}
