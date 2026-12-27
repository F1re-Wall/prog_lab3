package org.exvoid.task.creatures;

import org.exvoid.task.states.CreatureState;

public class Beetle extends Insect {
    public Beetle(String name) {
        super(name);
    }

    public void answer(Creature opponent) {
        setState(CreatureState.ARGUING);
        System.out.println(name + " огрызается в ответ: " + opponent.getName() + ", сам такой!");
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Beetle && super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public String toString() {
        return "Жук " + super.toString();
    }
}
