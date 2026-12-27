package org.exvoid.task.surround;

import org.exvoid.task.creatures.Creature;
import org.exvoid.task.exceptions.ShelterFullException;

import java.util.ArrayList;
import java.util.Objects;

public class Shelter {
    private final String name;
    private final int capacity;
    private final Door door;
    private final ArrayList<Creature> occupants = new ArrayList<Creature>();

    public Shelter(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
        this.door = new Door(); // композиция: дверь создаётся вместе с норой
    }

    public void enter(Creature creature) throws ShelterFullException {
        if (occupants.size() >= capacity) {
            throw new ShelterFullException(name, capacity);
        }
        occupants.add(creature);
    }

    public void leave(Creature creature) {
        occupants.remove(creature);
    }

    public boolean contains(Creature creature) {
        return occupants.contains(creature);
    }

    public boolean isEmpty() {
        return occupants.isEmpty();
    }

    public Door getDoor() {
        return door;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Shelter)) return false;
        Shelter other = (Shelter) o;
        return capacity == other.capacity && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, capacity);
    }

    @Override
    public String toString() {
        String result = name + " " + occupants.size() + "/" + capacity + ", " + door + ":";
        for (Creature creature : occupants) {
            result += "\n  - " + creature;
        }
        return result;
    }
}
