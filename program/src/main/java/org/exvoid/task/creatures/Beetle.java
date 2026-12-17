package org.exvoid.task.creatures;

import org.exvoid.task.exceptions.PanicException;
import org.exvoid.task.states.AlarmCause;
import org.exvoid.task.states.CreatureState;
import org.exvoid.task.states.Phase;
import org.exvoid.task.surround.Scene;
import java.util.Objects;

public class Beetle extends Creature
{
    public static final int MAX_PANIC = 10;
    public static final int PANIC_THRESHOLD = 7;

    private final int panic;
    private boolean vanished;
    private AlarmCause vanishCause;

    public Beetle(String name, int panic)
    {
        super(name);
        if (panic > MAX_PANIC)
            throw new PanicException("Превышен максимум паники: " + panic);
        this.panic = Math.max(0, panic);
    }

    public int getPanic() { return panic; }
    public boolean isVanished() { return vanished; }
    public AlarmCause getVanishCause() { return vanishCause; }

    public void vanish(AlarmCause cause)
    {
        this.vanished = true;
        this.vanishCause = cause;
        setState(CreatureState.VANISHED);
        System.out.printf("Жук %s исчез. Причина: %s%n", name, cause.getDescription());
    }

    @Override
    public void act(Scene scene) {
        if (vanished) return;

        switch (scene.getPhase()) {
            case ALARM -> vanish(scene.getRandomAlarmCause());
            case SHELTER_REACTION -> 
            {
                if (panic > PANIC_THRESHOLD && !scene.getShelter().isClosed())
                {
                    System.out.printf("Жук %s запаниковал и открыл дверь! (panic=%d)%n", name, panic);
                    throw new PanicException("Жук " + name + " открыл дверь в панике");
                }
            }
            default -> {}
        }
    }

    @Override
    public boolean equals(Object o)
    {
        if (!super.equals(o)) return false;
        Beetle b = (Beetle) o;
        return panic == b.panic && vanished == b.vanished;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(super.hashCode(), panic, vanished);
    }

    @Override
    public String toString()
    {
        return String.format("Beetle[name=%s, panic=%d, vanished=%s, state=%s]", name, panic, vanished, state);
    }
}