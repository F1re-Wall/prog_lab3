package org.exvoid.task.surround;

import org.exvoid.task.creatures.Creature;

import java.util.ArrayList;

public record Location(String name, ArrayList<Creature> creatures, Shelter shelter) {
    public Location {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("У локации должно быть имя");
        }
    }

    // локация без убежища
    public Location(String name, ArrayList<Creature> creatures) {
        this(name, creatures, null);
    }

    public void add(Creature creature) {
        creatures.add(creature);
    }

    public void remove(Creature creature) {
        creatures.remove(creature);
    }

    public boolean contains(Creature creature) {
        return creatures.contains(creature);
    }

    @Override
    public String toString() {
        String result = name + ":";
        if (creatures.isEmpty()) {
            return result + " никого";
        }
        for (Creature creature : creatures) {
            result += "\n  - " + creature;
        }
        return result;
    }
}
