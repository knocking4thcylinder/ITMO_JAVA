package lab34.classes;

import java.util.ArrayList;
import java.util.Objects;

import lab34.interfaces.StorableItem;

public class Cabinet {
    private ArrayList<StorableItem> items;
    private boolean locked;

    public Cabinet() {
        this.items = new ArrayList<>();
        this.locked = false;
    }

    public void addItem(StorableItem item) {
        items.add(item);
    }

    public StorableItem removeItem(StorableItem item) {
        items.remove(item);
        return item;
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

    public boolean contains(StorableItem item) {
        return items.contains(item);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cabinet cabinet = (Cabinet) o;
        return locked == cabinet.locked && Objects.equals(items, cabinet.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(items, locked);
    }
}
