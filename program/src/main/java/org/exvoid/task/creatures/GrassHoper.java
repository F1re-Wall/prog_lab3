package org.exvoid.task.creatures;

import org.exvoid.task.exceptions.PanicException;
import org.exvoid.task.states.CreatureState;
import org.exvoid.task.states.Phase;
import org.exvoid.task.surround.Scene;
import java.util.Objects;

public class GrassHoper extends Creature
{
    public static final int BRAVE_THRESHOLD = 4;

    private final int courage;

    public GrassHoper(String name, int courage)
    {
        super(name);
        this.courage = courage;
    }

    public int getCourage() { return courage; }

    @Override
    public void act(Scene scene)
    {
        if (scene.getPhase() != Phase.SHELTER_REACTION) return;

        if (courage > BRAVE_THRESHOLD)
        {
            setState(CreatureState.ON_GUARD);
            System.out.printf("Кузнечик %s не открывает дверь полиции (courage=%d)%n", name, courage);
        }
        else
        {
            System.out.printf("Кузнечик %s струсил и сдаёт пауков полиции (courage=%d)%n", name, courage);
            scene.getShelter().close();
            throw new PanicException("Кузнечик " + name + " предал пауков");
        }
    }

    @Override
    public boolean equals(Object o)
    {
        if (!super.equals(o)) return false;
        GrassHoper g = (GrassHoper) o;
        return courage == g.courage;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(super.hashCode(), courage);
    }

    @Override
    public String toString()
    {
        return String.format("GrassHoper[name=%s, courage=%d, state=%s]", name, courage, state);
    }
}