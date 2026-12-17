package org.exvoid.task.scenario;

import org.exvoid.task.creatures.*;
import org.exvoid.task.exceptions.*;
import org.exvoid.task.states.CreatureState;
import org.exvoid.task.states.Phase;
import org.exvoid.task.surround.Location;
import org.exvoid.task.surround.Scene;
import org.exvoid.task.surround.Shelter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Scenario
{
    private final Random random;
    private final Scene scene;
    private final GrassHoper grassHopper;
    private final SevenAndHalf seven;
    private final Limping limping;

    public Scenario(long seed)
    {
        this.random = new Random(seed);

        //INIT: рандомные поля
        int shelterCapacity = random.nextInt(3) + 1;
        int courage = random.nextInt(8) + 1;
        int fear = random.nextInt(8) + 1;
        boolean talkative = random.nextBoolean();
        int beetleCount = random.nextInt(3) + 1;

        //INIT: не рандомные
        Location location = new Location("Поляна", "Лесная поляна с норой-убежищем");
        Shelter shelter = new Shelter("Нора", shelterCapacity);

        List<Creature> creatures = new ArrayList<>();
        this.limping = new Limping();
        this.seven = new SevenAndHalf(fear, talkative);
        this.grassHopper = new GrassHoper("Кузя", courage);

        creatures.add(limping);
        creatures.add(seven);
        creatures.add(grassHopper);

        for (int i = 0; i < beetleCount; i++)
        {
            int panic = random.nextInt(Beetle.MAX_PANIC + 1);
            creatures.add(new Beetle("Beetle-" + (i + 1), panic));
        }

        this.scene = new Scene(location, shelter, creatures, random);
    }

    public void run() {
        initBanner();
        try {
            // ==== ALARM ====
            scene.setPhase(Phase.ALARM);
            if (!alarmPhase()) {
                resolution(false);
                return;
            }

            // ==== FLEE ====
            scene.setPhase(Phase.FLEE);
            if(!fleePhase())
            {
                resolution(true);
                return;
            }

            // ==== SHELTER_REACTION ====
            scene.setPhase(Phase.SHELTER_REACTION);
            if(!shelterReactionPhase())
            {
                resolution(true);
                return;
            }

            // ==== INSIDE ====
            scene.setPhase(Phase.INSIDE);
            for (Creature c : scene.getCreatures()) c.act(scene);
            resolution(false);

        }
        catch (PanicException e)
        {
            System.out.println("Непредвиденная паника: " + e.getMessage());
            resolution(true);
        }
    }

    private void initBanner() {
        System.out.println("===========[INIT]===========");
        System.out.println("Локация: " + scene.getLocation());
        System.out.println("Вместимость убежища: " + scene.getShelter().getCapacity());
        System.out.printf("Храбрость кузнечика: %d%n", grassHopper.getCourage());
        System.out.printf("Пугливость Семь с половиной: %d%n", seven.getFear());
        System.out.printf("Говорливость Семь с половиной: %s%n", seven.isTalkative() ? "да" : "нет");
        long beetleCount = scene.getCreatures().stream().filter(c -> c instanceof Beetle).count();
        System.out.printf("Количество жуков на поляне: %d%n", beetleCount);
    }

    private boolean alarmPhase()
    {
        System.out.println("\n===========[ALARM]===========");
        List<Beetle> beetles = scene.creaturesOf(Beetle.class);

        // Спор Семь с половиной и жука
        String beetleName = beetles.isEmpty() ? "(жуков нет)" : beetles.get(0).getName();
        System.out.printf("%s спорит с %s%n", seven.getName(), beetleName);

        // Реакция Семь с половиной
        seven.act(scene);

        if (!seven.isTalkative())
        {
            System.out.println("Полиция не привлечена - happy end!");
            return false;
        }

        // Жуки исчезают
        for (Beetle b : beetles) b.act(scene);
        return true;
    }

    private boolean fleePhase() {
        System.out.println("\n===========[FLEE]===========");
        Shelter shelter = scene.getShelter();
        List<Spider> spiders = scene.creaturesOf(Spider.class);

        for (Spider s : spiders) {
            s.setState(CreatureState.HIDING);
            System.out.printf("%s перешёл в состояние %s%n", s.getName(), s.getState());
        }

        for (Spider s : spiders) {
            try
            {
                shelter.enter(s);
            }
            catch(ShelterFullException e)
            {
                System.out.printf("Норка полная, пауки туда не влезли...");
                return false;
            }
            
            System.out.printf("%s укрылся в убежище (%d/%d)%n", s.getName(), shelter.getOccupants().size(), shelter.getCapacity());
        }
        return true;
    }

    private boolean shelterReactionPhase() {
        System.out.println("\n======[SHELTER_REACTION]======");

        // Реакция кузнечика
        try
        {
            grassHopper.act(scene);
        }
        catch (PanicException e)
        {
            System.out.println(e.getMessage());
            return false;
        }

        // Реакция остальных жуков
        for (Beetle b : scene.creaturesOf(Beetle.class))
        {
            try
            {
                b.act(scene);
            }
            catch (PanicException e)
            {
                System.out.println(e.getMessage());
                return false;
            }
        }
        return true;
    }

    private void resolution(boolean colony) {
        System.out.println("\n=========[RESOLUTION]=========");
        if (colony)
        {
            System.out.println("Пауки попали в колонию особо строгого режима на пожизненное заключение.");
        }
        else
        {
            System.out.println("Пауки спаслись, полиция их не поймала. Happy end!");
        }
    }
}