package lab34.classes;

import java.util.ArrayList;
import java.util.Objects;
import lab34.enums.ConflictSeverity;
import lab34.exceptions.ConflictEscalationException;
import lab34.records.InjuryDetails;

public class Conflict {

    private Korotyshka participant1;
    private Korotyshka participant2;
    private ConflictSeverity severity;
    private ArrayList<String> insults;
    private ArrayList<InjuryDetails> injuries;
    private boolean resolved;

    public Conflict(Korotyshka p1, Korotyshka p2) {
        this.participant1 = p1;
        this.participant2 = p2;
        this.severity = ConflictSeverity.MINOR;
        this.insults = new ArrayList<>();
        this.injuries = new ArrayList<>();
        this.resolved = false;
    }

    public ConflictSeverity getSeverity() {
        return severity;
    }

    public void escalate() throws ConflictEscalationException {
        severity = switch (severity) {
            case MINOR -> ConflictSeverity.MODERATE;
            case MODERATE -> ConflictSeverity.SEVERE;
            case SEVERE -> ConflictSeverity.CRITICAL;
            case CRITICAL -> throw new ConflictEscalationException(
                "Невозможно вывести конфликт на более высокий уровень",
                this
            );
        };
        System.out.println("Конфликт обострился до уровня: " + severity);
    }

    public void addInsult(String insult) {
        insults.add(insult);
        try {
            escalate();
        } catch (ConflictEscalationException e) {
            System.out.println(e.getMessage());
        }
    }

    public void addInjury(InjuryDetails injury) {
        injuries.add(injury);
        try {
            escalate();
        } catch (ConflictEscalationException e) {
            System.out.println(e.getMessage());
        }
    }

    public boolean isResolved() {
        return resolved;
    }

    public void resolve() {
        resolved = true;
        System.out.println(
            "Конфликт между " +
                participant1 +
                " и " +
                participant2 +
                " разрешён."
        );
    }

    public ArrayList<Korotyshka> getParticipants() {
        ArrayList<Korotyshka> participants = new ArrayList<>();
        participants.add(participant1);
        participants.add(participant2);
        return participants;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Conflict conflict = (Conflict) o;
        return (
            resolved == conflict.resolved &&
            severity == conflict.severity &&
            Objects.equals(participant1, conflict.participant1) &&
            Objects.equals(participant2, conflict.participant2) &&
            Objects.equals(insults, conflict.insults) &&
            Objects.equals(injuries, conflict.injuries)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(participant1, participant2, severity, insults, injuries, resolved);
    }
}
