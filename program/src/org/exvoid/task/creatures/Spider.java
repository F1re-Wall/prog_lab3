package org.exvoid.task.creatures;

import org.exvoid.task.states.CreatureState;
import org.exvoid.task.surround.Location;

import java.util.Objects;

public abstract class Spider extends Creature {
    protected final double legCount;

    public Spider(String name, double legCount) {
        super(name);
        this.legCount = legCount;
    }

    @Override
    public void reactToDanger(Location here, Location refuge) {
        setState(CreatureState.FRIGHTENED);
        System.out.println(name + " пугается и ищет, где спрятаться.");
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Spider) || !super.equals(o)) return false;
        Spider other = (Spider) o;
        return legCount == other.legCount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, legCount);
    }

    @Override
    public String toString() {
        return "Паук " + super.toString() + ", ног: " + legCount;
    }
}
