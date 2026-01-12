package lab34.classes;

import java.util.Objects;

import lab34.interfaces.StorableItem;

public class Meal implements StorableItem {
    private String type;
    private boolean hot;

    public Meal(String type, boolean hot) {
        this.type = type;
        this.hot = hot;
    }

    public String getType() {
        return type;
    }

    public boolean isHot() {
        return hot;
    }

    public void serve(Korotyshka person) {
        System.out.println(person + " был подан ужин: " + this + ".");
    }

    @Override
    public boolean canBeStored() {
        return true;
    }

    @Override
    public int getStorageSpace() {
        return 1;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Meal meal = (Meal) o;
        return hot == meal.hot && Objects.equals(type, meal.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, hot);
    }

    @Override
    public String toString() {
        return type + (hot ? " (горячий)" : " (холодный)");
    }
}
