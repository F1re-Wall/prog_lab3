package org.exvoid.task.exceptions;

public class ShelterFullException extends Exception {
    public ShelterFullException(String shelterName, int capacity) {
        super("убежище '" + shelterName + "' заполнено (вместимость " + capacity + ")");
    }

    @Override
    public String getMessage() {
        return "ПЕРЕПОЛНЕНИЕ: " + super.getMessage();
    }
}
