package org.exvoid.task.creatures;

import org.exvoid.task.states.CreatureState;
import org.exvoid.task.states.Phase;
import org.exvoid.task.surround.Scene;
import java.util.List;

public class Limping extends Spider
{
    public static final int LEG_COUNT = 8;

    public Limping()
    {
        super("Limping", LEG_COUNT);
    }

    @Override
    public void act(Scene scene)
    {
        if (scene.getPhase() != Phase.INSIDE) return;

        List<SevenAndHalf> sevens = scene.creaturesOf(SevenAndHalf.class);
        if (sevens.isEmpty()) return;

        SevenAndHalf seven = sevens.get(0);
        if (seven.isTalkative() || seven.getFear() > 5)
        {
            setState(CreatureState.REGRETFUL);
            System.out.printf("%s сожалеет, что взял с собой %s%n", name, seven.getName());
        }
        else
        {
            System.out.printf("%s не сожалеет о своём выборе%n", name);
        }
    }

    @Override
    public String toString()
    {
        return String.format("Limping[name=%s, legs=%.1f, state=%s]", name, legCount, state);
    }
}