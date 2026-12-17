package org.exvoid.task.exceptions;

public class ShelterFullException extends Exception {
    private final String shelterName;
    private final int capacity;

    public ShelterFullException(String shelterName, int capacity) {
        super("Убежище '" + shelterName + "' заполнено (вместимость " + capacity + ")");
        this.shelterName = shelterName;
        this.capacity = capacity;
    }

    public String getShelterName() { return shelterName; }
    public int getCapacity() { return capacity; }

    @Override
    public String getMessage() {
        return "ПЕРЕПОЛНЕНИЕ УБЕЖИЩА: " + super.getMessage();
    }
}