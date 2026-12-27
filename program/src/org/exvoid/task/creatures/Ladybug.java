package org.exvoid.task.creatures;

import java.util.Objects;

public class Ladybug extends Insect {
    private final int dots;

    public Ladybug(String name, int dots) {
        super(name);
        this.dots = dots;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Ladybug) || !super.equals(o)) return false;
        Ladybug other = (Ladybug) o;
        return dots == other.dots;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, dots);
    }

    @Override
    public String toString() {
        return "Божья коровка " + super.toString() + ", точек: " + dots;
    }
}
