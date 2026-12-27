package org.exvoid.task;

import org.exvoid.task.creatures.Beetle;
import org.exvoid.task.creatures.Creature;
import org.exvoid.task.creatures.GrassHopper;
import org.exvoid.task.creatures.Ladybug;
import org.exvoid.task.creatures.Limping;
import org.exvoid.task.creatures.Policeman;
import org.exvoid.task.creatures.SevenAndHalf;
import org.exvoid.task.surround.Location;
import org.exvoid.task.surround.Shelter;

import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        long seed = args.length > 0 ? Long.parseLong(args[0]) : System.currentTimeMillis();
        Random random = new Random(seed);
        System.out.println("Seed: " + seed);

        //Локации
        Shelter burrow = new Shelter("Норка", random.nextInt(3) == 0 ? 2 : 3);
        Location meadow = new Location("Поляна", new ArrayList<Creature>(), burrow);
        Location underground = new Location("Под землёй", new ArrayList<Creature>());
        Location colony = new Location("Колония строгого режима", new ArrayList<Creature>());

        //Персонажи
        SevenAndHalf seven = new SevenAndHalf(random.nextInt(8) + 1, random.nextInt(4) != 0);
        Limping limping = new Limping();
        GrassHopper grassHopper = new GrassHopper("Кузя", random.nextInt(8) + 1);
        Policeman policeman = new Policeman("Сержант Шлемь");
        Beetle beetle = new Beetle("Жора");

        meadow.add(seven);
        meadow.add(limping);
        meadow.add(grassHopper);
        meadow.add(beetle);
        int ladybugCount = random.nextInt(3) + 1;
        for (int i = 1; i <= ladybugCount; i++) {
            meadow.add(new Ladybug("Точка-" + i, random.nextInt(7) + 1));
        }

        /*System.out.println("Мест: " + burrow.getCapacity());
        System.out.println(meadow);
        System.out.println();*/

        seven.argue(beetle, policeman);
        policeman.come(meadow);
        policeman.raiseAlarm(meadow, underground);

        grassHopper.goHome(meadow);
        grassHopper.letIn(seven, meadow);
        grassHopper.letIn(limping, meadow);
        grassHopper.closeDoor(meadow);
        grassHopper.standGuard(meadow);

        seven.tremble(burrow);
        limping.regret(seven);

        policeman.arrest(seven, meadow, colony);
        policeman.arrest(limping, meadow, colony);
        policeman.knock(burrow.getDoor());
        grassHopper.answerKnock(meadow);
        policeman.listen(seven, burrow);
        policeman.search(burrow, seven, colony);
        policeman.search(burrow, limping, colony);
        policeman.closeCase(seven, limping, colony);
        policeman.leave(meadow);

        /*System.out.println();
        System.out.println(meadow);
        System.out.println(underground);
        System.out.println(burrow);
        System.out.println(colony);*/
    }
}
