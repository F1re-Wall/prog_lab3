package org.exvoid.task.states;

public enum CreatureState {
    CALM("спокоен"),
    ARGUING("спорит"),
    FRIGHTENED("напуган"),
    HIDING("прячется"),
    TREMBLING("дрожит"),
    REGRETFUL("раскаивается"),
    ON_GUARD("на страже"),
    VANISHED("исчез"),
    ARRESTED("арестован");

    private final String description;

    CreatureState(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}
