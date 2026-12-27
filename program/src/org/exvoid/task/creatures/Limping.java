package org.exvoid.task.creatures;

import org.exvoid.task.states.CreatureState;

public class Limping extends Spider {
    public Limping() {
        super("Хромоног", 8);
    }

    public void regret(SevenAndHalf companion) {
        if (state != CreatureState.HIDING && state != CreatureState.FRIGHTENED) return;

        setState(CreatureState.REGRETFUL);
        System.out.println(name + " начинает раскаиваться, что взял с собой такого спутника: "
                + companion.getName());
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Limping && super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
