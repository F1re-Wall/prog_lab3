package org.exvoid.task.creatures;

import org.exvoid.task.exceptions.PanicException;
import org.exvoid.task.states.CreatureState;
import org.exvoid.task.surround.Door;
import org.exvoid.task.surround.Location;
import org.exvoid.task.surround.Shelter;

import java.util.ArrayList;

public class Policeman extends Creature {
    private boolean alerted = false;
    private boolean onScene = false;

    public Policeman(String name) {
        super(name);
    }

    public void hearNoise(Creature source) {
        alerted = true;
        System.out.println(name + " слышит шум: это " + source.getName() + "!");
    }

    public void come(Location location) {
        if (!alerted) {
            System.out.println("Полиция ничего не услышала. На поляне тихо.");
            return;
        }
        onScene = true;
        location.add(this);
        System.out.println(name + " прибывает. Локация: " + location.name());
    }

    public void raiseAlarm(Location here, Location refuge) {
        if (!onScene) return;

        System.out.println("Тревога: полиция пришла разбираться из-за спора!");

        ArrayList<Creature> witnesses = new ArrayList<Creature>(here.creatures());
        for (Creature creature : witnesses) {
            creature.reactToDanger(here, refuge);
        }
    }

    @Override
    public void reactToDanger(Location here, Location refuge) {
        System.out.println(name + " сам и есть источник тревоги.");
    }

    public void arrest(Spider spider, Location from, Location colony) {
        if (!onScene || !from.contains(spider)) return;

        from.remove(spider);
        sendToColony(spider, colony);
    }

    public void knock(Door door) {
        if (!onScene) return;

        System.out.println(name + " стучится в дверь.");
        door.knock();
    }

    public void listen(SevenAndHalf suspect, Shelter shelter) {
        Door door = shelter.getDoor();
        if (!door.isKnocked() || door.isOpen() || !shelter.contains(suspect)) return;

        System.out.println(name + " прислушивается у двери...");
        try {
            suspect.keepSilent();
        } catch (PanicException e) {
            System.out.println(e.getMessage());
            System.out.println(name + " выламывает дверь!");
            door.open();
        }
    }

    public void search(Shelter shelter, Spider spider, Location colony) {
        if (!shelter.getDoor().isOpen() || !shelter.contains(spider)) return;

        shelter.leave(spider);
        sendToColony(spider, colony);
    }

    //Если обоих поймали
    public void closeCase(Spider first, Spider second, Location colony) {
        if (first.getState() != CreatureState.ARRESTED || second.getState() != CreatureState.ARRESTED) return;

        System.out.println(name + " закрывает дело: оба паука пойманы.");
        System.out.println();
        System.out.println(colony);
    }

    public void leave(Location location) {
        if (!onScene) return;

        onScene = false;
        location.remove(this);
        System.out.println(name + " уходит.");
    }

    private void sendToColony(Spider spider, Location colony) {
        colony.add(spider);
        spider.setState(CreatureState.ARRESTED);
        System.out.println(name + " арестовывает: " + spider.getName() + " -> " + colony.name());
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Policeman && super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public String toString() {
        return "Полицейский " + super.toString();
    }
}
