package lab34.exceptions;

import lab34.records.ArrestInfo;

public class IllegalArrestException extends Exception {
    private static final long serialVersionUID = 1L;
    private ArrestInfo arrestInfo;
    private String reason;

    public IllegalArrestException(String message, ArrestInfo arrestInfo) {
        super(message);
        this.arrestInfo = arrestInfo;
        this.reason = message;
    }

    public ArrestInfo getArrestInfo() {
        return arrestInfo;
    }

    public String getReason() {
        return reason;
    }

    @Override
    public String getMessage() {
        return reason + ": " + arrestInfo;
    }
}
