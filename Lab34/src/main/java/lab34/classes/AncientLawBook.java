package lab34.classes;

import lab34.records.InjuryDetails;

import java.util.ArrayList;
import java.util.Objects;

public class AncientLawBook extends Book {
    private boolean storedInCabinet;

    public AncientLawBook(String title) {
        super(title, lab34.enums.BookType.ANCIENT_LAWS);
        this.storedInCabinet = true;
    }

    public boolean isStoredInCabinet() {
        return storedInCabinet;
    }

    public void retrieveFromCabinet() {
        storedInCabinet = false;
        System.out.println("Книга была достана из шкафа.");
    }

    public int calculateArrestDays(ArrayList<InjuryDetails> offenses) {
        int totalDays = 0;
        for (InjuryDetails injury : offenses) {
            totalDays += injury.injuryType().getArrestDays();
        }
        return totalDays;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        AncientLawBook that = (AncientLawBook) o;
        return storedInCabinet == that.storedInCabinet;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), storedInCabinet);
    }

    @Override
    public String toString() {
        return "Древняя книга законов: " + getTitle() + (storedInCabinet ? " (в шкафу)" : " (извлечена)");
    }
}
