package lab34.classes;

import lab34.records.InjuryDetails;

import java.util.ArrayList;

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
        System.out.println("Книга была достата из шкафа.");
    }

    public int calculateArrestDays(ArrayList<InjuryDetails> offenses) {
        int totalDays = 0;
        for (InjuryDetails injury : offenses) {
            totalDays += injury.injuryType().getArrestDays();
        }
        return totalDays;
    }
}
