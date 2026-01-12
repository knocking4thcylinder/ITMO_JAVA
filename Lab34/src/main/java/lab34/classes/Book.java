package lab34.classes;

import lab34.enums.BookType;
import lab34.interfaces.Readable;
import lab34.interfaces.StorableItem;
import lab34.records.LawRecord;

import java.util.ArrayList;
import java.util.Objects;

public class Book implements StorableItem, Readable {
    private String title;
    private BookType type;
    private ArrayList<LawRecord> laws;
    private int ageYears;

    public Book(String title, BookType type) {
        this.title = title;
        this.type = type;
        this.laws = new ArrayList<>();
        this.ageYears = 0;
    }

    public String getTitle() {
        return title;
    }

    public BookType getType() {
        return type;
    }

    public void addLaw(LawRecord law) {
        laws.add(law);
    }

    public ArrayList<LawRecord> getLaws() {
        return laws;
    }

    public LawRecord findLaw(String offense) {
        for (LawRecord law : laws) {
            if (law.offence().toLowerCase().contains(offense.toLowerCase())) {
                return law;
            }
        }
        return null;
    }

    public int getAgeYears() {
        return ageYears;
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
    public String read() {
        return "Содержимое книги: " + title;
    }

    @Override
    public String getContent() {
        StringBuilder sb = new StringBuilder();
        sb.append("Книга: ").append(title).append("\n");
        sb.append("Тип: ").append(type).append("\n");
        sb.append("Законы:\n");
        for (LawRecord law : laws) {
            sb.append("- ").append(law.offence()).append(": ").append(law.daysOfArrest()).append(" суток\n");
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return ageYears == book.ageYears &&
               type == book.type &&
               Objects.equals(title, book.title) &&
               Objects.equals(laws, book.laws);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, type, ageYears, laws);
    }

    @Override
    public String toString() {
        return "Книга: " + title + " (" + type + ")";
    }
}
