package org.exvoid.task.surround;

import org.exvoid.task.creatures.Creature;
import org.exvoid.task.states.AlarmCause;
import org.exvoid.task.states.Phase;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Scene {
    private final Location location;
    private final Shelter shelter;
    private final List<Creature> creatures;
    private final Random random;
    private Phase phase = Phase.INIT;

    public Scene(Location location, Shelter shelter, List<Creature> creatures, Random random) {
        this.location = location;
        this.shelter = shelter;
        this.creatures = creatures;
        this.random = random;
    }

    public Location getLocation() { return location; }
    public Shelter getShelter() { return shelter; }
    public List<Creature> getCreatures() { return creatures; }
    public Phase getPhase() { return phase; }
    public void setPhase(Phase p) { this.phase = p; }
    public Random getRandom() { return random; }

    public AlarmCause getRandomAlarmCause()
    {
        AlarmCause[] values = AlarmCause.values();
        return values[random.nextInt(values.length)];
    }

    public <T extends Creature> List<T> creaturesOf(Class<T> type)
    {
        List<T> result = new ArrayList<>();
        for (Creature c : creatures)
            if (type.isInstance(c)) result.add(type.cast(c));
        return result;
    }
}