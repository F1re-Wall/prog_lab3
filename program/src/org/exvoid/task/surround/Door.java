package org.exvoid.task.surround;

import java.util.Objects;

public class Door implements Openable {
    private boolean opened = false;
    private boolean knocked = false;

    public void knock() {
        knocked = true;
        System.out.println("Дверь: ТУК-ТУК-ТУК!");
    }

    @Override
    public void open() {
        opened = true;
        System.out.println("Дверь открыта.");
    }

    @Override
    public void close() {
        opened = false;
        System.out.println("Дверь закрыта.");
    }

    @Override
    public boolean isOpen() {
        return opened;
    }

    public boolean isKnocked() {
        return knocked;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Door)) return false;
        Door other = (Door) o;
        return opened == other.opened && knocked == other.knocked;
    }

    @Override
    public int hashCode() {
        return Objects.hash(opened, knocked);
    }

    @Override
    public String toString() {
        return "Door[opened=" + opened + ", knocked=" + knocked + "]";
    }
}
