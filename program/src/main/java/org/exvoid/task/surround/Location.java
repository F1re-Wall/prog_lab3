package org.exvoid.task.surround;

public record Location(String name, String description) {
    public Location
    {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Location name required");
    }
}