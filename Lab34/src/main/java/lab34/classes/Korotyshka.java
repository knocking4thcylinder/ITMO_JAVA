package lab34.classes;

import java.util.ArrayList;
import java.util.Objects;

import lab34.enums.ClothingStyle;
import lab34.enums.EmotionalState;
import lab34.interfaces.Movable;
import lab34.records.InjuryDetails;
import lab34.records.Location;

public class Korotyshka implements Movable {
    private String name;
    private Location location;
    private ClothingStyle clothingStyle;
    private EmotionalState emotionalState;
    ArrayList<InjuryDetails> injuries;
    ArrayList<Clothing> outfit;
    boolean inCustody;

    public Korotyshka(String name) {
        this.name = name;
        this.injuries = new ArrayList<>();
        this.outfit = new ArrayList<>();
        this.emotionalState = EmotionalState.CALM;
        this.inCustody = false;
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public ClothingStyle getClothingStyle() {
        return clothingStyle;
    }

    public void setClothingStyle(ClothingStyle clothingStyle) {
        this.clothingStyle = clothingStyle;
    }

    public EmotionalState getEmotionalState() {
        return emotionalState;
    }

    public void setEmotionalState(EmotionalState emotionalState) {
        this.emotionalState = emotionalState;
    }

    public ArrayList<InjuryDetails> getInjuries() {
        return injuries;
    }

    public ArrayList<Clothing> getOutfit() {
        return outfit;
    }

    public boolean isInCustody() {
        return inCustody;
    }

    public void setInCustody(boolean inCustody) {
        this.inCustody = inCustody;
    }

    public void stepOn(Korotyshka other) {
        System.out.println(name + " наступил на ногу " + other.getName() + ".");
        other.setEmotionalState(EmotionalState.ANGRY);
        System.out.println(other.getName() + " рассердился.");
    }

    public void insult(Korotyshka other) {
        System.out.println(name + " начал обзывать " + other.getName() + " разными словами.");
        other.setEmotionalState(EmotionalState.ANGRY);
        System.out.println("Моментально образовалась толпа.");
    }

    public void wearClothing(Clothing clothing) {
        outfit.add(clothing);
        System.out.println(name + " надел " + clothing + ".");
    }

    public void addInjury(InjuryDetails injury) {
        injuries.add(injury);
        System.out.println(name + " получил " + injury.injuryDescription() + ".");
    }

    @Override
    public void move(Location destination) {
        System.out.println(name + " перешел в " + destination + ".");
        this.location = destination;
    }

    @Override
    public boolean canMove() {
        return !inCustody;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Korotyshka that = (Korotyshka) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name;
    }
}
