package org.exvoid.task.creatures;

import org.exvoid.task.states.CreatureState;
import org.exvoid.task.surround.Location;

public abstract class Insect extends Creature {
    public Insect(String name) {
        super(name);
    }

    public void flyAway(Location from, Location to) {
        from.remove(this);
        to.add(this);
        setState(CreatureState.VANISHED);
        System.out.println(name + " улетает: " + from.name() + " -> " + to.name());
    }

    @Override
    public void reactToDanger(Location here, Location refuge) {
        flyAway(here, refuge);
    }
}
