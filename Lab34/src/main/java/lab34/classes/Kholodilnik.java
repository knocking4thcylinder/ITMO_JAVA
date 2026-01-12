package lab34.classes;

import lab34.exceptions.RoomLockedException;

import java.util.Objects;

public class Kholodilnik extends Room {

    private String originStory;
    private boolean originKnown;

    public Kholodilnik() {
        super("Комната для задержанных", "холодильник");
        this.originKnown = false;
        this.originStory =
            "происхождение названия затерялось во мраке прошлого";
    }

    public String getOriginStory() {
        return originStory;
    }

    public boolean isOriginKnown() {
        return originKnown;
    }

    public void confine(Korotyshka person) throws RoomLockedException {
        if (this.isLocked()) {
            throw new RoomLockedException("Невозможно поместить " + person.getName() + " в комнату " + this.getNickname(), this);
        }
        addOccupant(person);
        person.setInCustody(true);
        System.out.println(person + " был оставлен в " + getNickname() + ".");
    }

    public boolean hasNormalTemperature() {
        return getTemperature() >= 18 && getTemperature() <= 25;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Kholodilnik that = (Kholodilnik) o;
        return originKnown == that.originKnown &&
               Objects.equals(originStory, that.originStory);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), originStory, originKnown);
    }
}
