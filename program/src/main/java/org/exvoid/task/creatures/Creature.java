package org.exvoid.task.creatures;

import org.exvoid.task.states.CreatureState;
import org.exvoid.task.surround.Scene;
import java.util.Objects;

public abstract class Creature implements Describable
{
    protected final String name;
    protected CreatureState state = CreatureState.CALM;

    public Creature(String name) 
    {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Creature name required");
        this.name = name;
    }

    public String getName() { return name; }
    public CreatureState getState() { return state; }
    public void setState(CreatureState state) { this.state = state; }

    @Override
    public String describe() { return toString(); }

    public abstract void act(Scene scene);

    @Override
    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Creature other = (Creature) o;
        return Objects.equals(name, other.name) && state == other.state;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, state);
    }

    @Override
    public String toString() 
    {
        return String.format("%s[name=%s, state=%s]", getClass().getSimpleName(), name, state);
    }
}