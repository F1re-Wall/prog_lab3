package org.exvoid.task.creatures;

import org.exvoid.task.surround.Scene;
import java.util.Objects;

public abstract class Spider extends Creature
{
    protected final double legCount;

    public Spider(String name, double legCount)
    {
        super(name);
        this.legCount = legCount;
    }

    public double getLegCount() { return legCount; }

    @Override
    public boolean equals(Object o)
    {
        if (!super.equals(o)) return false;
        Spider s = (Spider) o;
        return Double.compare(legCount, s.legCount) == 0;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(super.hashCode(), legCount);
    }

    @Override
    public String toString()
    {
        return String.format("Spider[name=%s, legs=%.1f, state=%s]", name, legCount, state);
    }
}