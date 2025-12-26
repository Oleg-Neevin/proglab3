package ru.oneevin.staff;

public record Location(String name, boolean requiresFlight) {

    public Location(String name) {
        this(name, false);
    }
}


 /*
class ru.oneevin.staff.Location {
    private final String name;
    private final boolean requiresFlight;

    public ru.oneevin.staff.Location(String name, boolean requiresFlight) {
        this.name = name;
        this.requiresFlight = requiresFlight;
    }

    public ru.oneevin.staff.Location(String name) {
        this(name, false);
    }

    public String getName() {
        return name;
    }

    public boolean requiresFlight() {
        return requiresFlight;
    }
}
  */