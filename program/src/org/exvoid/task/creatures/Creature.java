package org.exvoid.task.creatures;

import org.exvoid.task.states.CreatureState;
import org.exvoid.task.surround.Location;

public abstract class Creature {
    protected final String name;
    protected CreatureState state = CreatureState.CALM;

    public Creature(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("У существа должно быть имя");
        }
        this.name = name;
    }

    // Каждый реагирует на опасность по-своему (полиморфизм)
    public abstract void reactToDanger(Location here, Location refuge);

    public String getName() {
        return name;
    }

    public CreatureState getState() {
        return state;
    }

    public void setState(CreatureState state) {
        this.state = state;
    }

    // state в equals и hashCode не входит: он меняется, пока объект лежит в списках
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Creature)) return false;
        Creature other = (Creature) o;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return name + " (" + state + ")";
    }
}
