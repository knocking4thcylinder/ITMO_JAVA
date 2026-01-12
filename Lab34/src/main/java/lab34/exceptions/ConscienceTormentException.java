package lab34.exceptions;

import lab34.classes.Conscience;

public class ConscienceTormentException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private Conscience conscience;
    private int tormentLevel;

    public ConscienceTormentException(String message, Conscience conscience, int level) {
        super(message);
        this.conscience = conscience;
        this.tormentLevel = level;
    }

    public Conscience getConscience() {
        return conscience;
    }

    public int getTormentLevel() {
        return tormentLevel;
    }

    @Override
    public String getMessage() {
        return super.getMessage() + ": Совесть донимает на уровне " + tormentLevel;
    }
}
