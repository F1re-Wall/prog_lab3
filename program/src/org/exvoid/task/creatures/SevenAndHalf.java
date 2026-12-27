package org.exvoid.task.creatures;

import org.exvoid.task.exceptions.PanicException;
import org.exvoid.task.states.CreatureState;
import org.exvoid.task.surround.Shelter;

import java.util.Objects;
import java.util.Random;

public class SevenAndHalf extends Spider {
    public static final int FEAR_THRESHOLD = 5;
    public static final int PANIC_THRESHOLD = 7;

    private final int fear;
    private final boolean talkative;

    public SevenAndHalf(int fear, boolean talkative) {
        super("Семь с половиной", 7.5);
        this.fear = fear;
        this.talkative = talkative;
    }

    public void argue(Beetle opponent, Policeman policeman) {
        setState(CreatureState.ARGUING);
        System.out.println(name + " затевает спор с первым встречным: " + opponent.getName());
        opponent.answer(this);
        if (talkative) {
            System.out.println(name + " болтает так громко, что слышно на всю округу!");
            policeman.hearNoise(this);
        } else {
            System.out.println(name + " быстро замолкает.");
        }
    }

    public void tremble(Shelter shelter) {
        if (!shelter.contains(this)) return;

        if (fear > FEAR_THRESHOLD) {
            setState(CreatureState.TREMBLING);
            System.out.println(name + " весь дрожит от страха (страх " + fear + ")");
        } else {
            System.out.println(name + " держится спокойно (страх " + fear + ")");
        }
    }

    public void keepSilent() {
        if (fear >= PANIC_THRESHOLD) {
            throw new PanicException(name + " не выдерживает и взвизгивает");
        }
        System.out.println(name + " сидит тихо.");
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof SevenAndHalf) || !super.equals(o)) return false;
        SevenAndHalf other = (SevenAndHalf) o;
        return fear == other.fear && talkative == other.talkative;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), fear, talkative);
    }

    @Override
    public String toString() {
        return super.toString() + ", страх: " + fear + ", болтливый: " + (talkative ? "да" : "нет");
    }
}
