package org.exvoid.task;

import org.exvoid.task.scenario.Scenario;

public class Main {
    public static void main(String[] args)
    {
        long seed = args.length > 0 ? Long.parseLong(args[0]) : System.currentTimeMillis();
        System.out.println("Seed: " + seed);
        new Scenario(seed).run();
    }
}