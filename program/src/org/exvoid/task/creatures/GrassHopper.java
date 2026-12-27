package org.exvoid.task.creatures;

import org.exvoid.task.exceptions.ShelterFullException;
import org.exvoid.task.states.CreatureState;
import org.exvoid.task.surround.Door;
import org.exvoid.task.surround.Location;
import org.exvoid.task.surround.Shelter;

import java.util.Objects;

public class GrassHopper extends Insect {
    public static final int BRAVE_THRESHOLD = 4;

    private final int courage;

    public GrassHopper(String name, int courage) {
        super(name);
        this.courage = courage;
    }

    // Кузнечик не улетает: у него тут дом
    @Override
    public void reactToDanger(Location here, Location refuge) {
        setState(CreatureState.ON_GUARD);
        System.out.println(name + " настораживается и бежит к своей норке.");
    }

    public void goHome(Location location) {
        if (state != CreatureState.ON_GUARD) return;

        Shelter burrow = location.shelter();
        burrow.getDoor().open();
        try {
            burrow.enter(this);
            location.remove(this);
            System.out.println(name + " заходит в свою норку.");
        } catch (ShelterFullException e) {
            System.out.println(e.getMessage());
        }
    }

    public void letIn(Spider guest, Location location) {
        if (guest.getState() != CreatureState.FRIGHTENED) return;

        try {
            location.shelter().enter(guest);
            location.remove(guest);
            guest.setState(CreatureState.HIDING);
            System.out.println(guest.getName() + " укрывается в норке кузнечика.");
        } catch (ShelterFullException e) {
            System.out.println(e.getMessage() + ". " + guest.getName() + " остаётся снаружи!");
        }
    }

    public void closeDoor(Location location) {
        Shelter burrow = location.shelter();
        if (!burrow.contains(this)) return;

        System.out.println(name + " поспешно закрывает входную дверь.");
        burrow.getDoor().close();
    }

    public void standGuard(Location location) {
        if (!location.shelter().contains(this)) return;

        setState(CreatureState.ON_GUARD);
        System.out.println(name + " встаёт у порога на страже.");
    }

    public void answerKnock(Location location) {
        Door door = location.shelter().getDoor();
        if (!door.isKnocked()) return;

        if (courage > BRAVE_THRESHOLD) {
            System.out.println(name + ": \"Никого нет дома!\" (храбрость " + courage + ")");
        } else {
            System.out.println(name + " трусит и отпирает дверь (храбрость " + courage + ")");
            door.open();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof GrassHopper) || !super.equals(o)) return false;
        GrassHopper other = (GrassHopper) o;
        return courage == other.courage;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, courage);
    }

    @Override
    public String toString() {
        return "Кузнечик " + super.toString() + ", храбрость: " + courage;
    }
}
