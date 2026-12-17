package org.exvoid.task.surround;

import java.util.ArrayList;
import java.util.List;
import org.exvoid.task.creatures.Creature;
import org.exvoid.task.exceptions.ShelterFullException;

public class Shelter implements Closable
{
    private final String name;
    private List<Creature> occupants = new ArrayList<Creature>();
    private final int capacity;
    private boolean closed = false;


    public Shelter(String name, int capacity)
    {
        this.name = name;
        this.capacity = capacity;
    }

    public String getName()
    {
        return name;
    }

    public int getCapacity()
    {
        return capacity;
    }

    public List<Creature> getOccupants()
    {
        return occupants;
    }

    public void enter(Creature c) throws ShelterFullException{
        if (closed || occupants.size() >= capacity) 
            throw new ShelterFullException("Shelter is Full", capacity);
        occupants.add(c);
    }

    @Override
    public void close()
    {
        closed = true;
    }

    @Override
    public boolean isClosed()
    {
        return closed;
    }

    @Override
    public String toString()
    {
        return String.format("Shelter[%s, %d/%d, closed=%s]",name, occupants.size(), capacity, closed);
    }
}