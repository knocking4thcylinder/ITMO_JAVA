package lab34.interfaces;

import lab34.classes.Korotyshka;

public interface Wearable {
    void wear(Korotyshka wearer);
    void takeOff(Korotyshka wearer);
    boolean isFashionable();
}
