package org.exvoid.task.states;

public enum AlarmCause {
    POLICE_SIREN("полицейская сирена"),
    SPOTLIGHT("прожектор"),
    DOG_BARKING("лай собак"),
    MEGAPHONE("громкоговоритель"),
    HELICOPTER("вертолёт");

    private final String description;

    AlarmCause(String description) { this.description = description; }

    public String getDescription() { return description; }

    @Override
    public String toString() { return description; }
}