package lab34.classes;

public class Kholodilnik extends Room {
    private String originStory;
    private boolean originKnown;

    public Kholodilnik() {
        super("Комната для задержанных", "холодильник");
        this.originKnown = false;
        this.originStory = "происхождение названия затерялось во мраке прошлого";
    }

    public String getOriginStory() {
        return originStory;
    }

    public boolean isOriginKnown() {
        return originKnown;
    }

    public void confine(Korotyshka person) {
        if (isLocked()) {
            addOccupant(person);
            person.setInCustody(true);
            System.out.println(person + " был оставлен в " + getNickname() + ".");
        }
    }

    public boolean hasNormalTemperature() {
        return getTemperature() >= 18 && getTemperature() <= 25;
    }
}
