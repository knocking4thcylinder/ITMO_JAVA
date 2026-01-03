package lab34.enums;


public enum InjuryType {
    BACK_OF_THE_HEAD_HIT(1),
    HAND_BITE(3),
    UNDER_EYE_BRUISE(3),
    STEPPED_ON_FOOT(0);

    private int arrestDays;

    private InjuryType(int arrestDays) {
        this.arrestDays = arrestDays;
    }

    public int getArrestDays() {
        return this.arrestDays;
    }
}
