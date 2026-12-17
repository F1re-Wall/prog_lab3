package org.exvoid.task.creatures;

import org.exvoid.task.states.CreatureState;
import org.exvoid.task.states.Phase;
import org.exvoid.task.surround.Scene;
import java.util.Objects;

public class SevenAndHalf extends Spider
{
    public static final double LEG_COUNT = 7.5;
    public static final int FEAR_THRESHOLD = 5;

    protected final boolean talkative;
    protected final int fear;

    public SevenAndHalf(int fear, boolean talkative)
    {
        super("Seven and Half", LEG_COUNT);
        this.fear = fear;
        this.talkative = talkative;
    }

    public boolean isTalkative() { return talkative; }
    public int getFear() { return fear; }

    @Override
    public void act(Scene scene)
    {
        switch (scene.getPhase())
        {
            case ALARM ->
            {
                if (talkative)
                {
                    setState(CreatureState.ON_GUARD);
                    System.out.printf("%s (говорливый) привлекает внимание полиции!%n", name);
                }
                else
                {
                    System.out.printf("%s спорит, но полицию не привлекает%n", name);
                }
            }
            case INSIDE ->
            {
                if (fear > FEAR_THRESHOLD)
                {
                    setState(CreatureState.FRIGHTEND);
                    System.out.printf("%s дрожит от страха (fear=%d)%n", name, fear);
                }
                else
                {
                    System.out.printf("%s держится спокойно (fear=%d)%n", name, fear);
                }
            }
            default -> {}
        }
    }

    @Override
    public boolean equals(Object o)
    {
        if (!super.equals(o)) return false;
        SevenAndHalf s = (SevenAndHalf) o;
        return fear == s.fear && talkative == s.talkative;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(super.hashCode(), fear, talkative);
    }

    @Override
    public String toString()
    {
        return String.format("SevenAndHalf[name=%s, legs=%.1f, fear=%d, talkative=%s, state=%s]", name, legCount, fear, talkative, state);
    }
}