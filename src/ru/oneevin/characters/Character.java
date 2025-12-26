package ru.oneevin.characters;

import ru.oneevin.interfaces.Flyable;
import ru.oneevin.interfaces.Observable;
import ru.oneevin.staff.FlightRequiredException;
import ru.oneevin.staff.Location;

import java.util.Objects;
import java.util.Random;

public abstract class Character implements Observable {
    protected String name;
    protected Location location;
    protected static final Random random = new Random();

    public Character(String name, Location location) {
        this.name = name;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {
        return location;
    }

    public void moveTo(Location newLocation) throws FlightRequiredException {
        if (newLocation.requiresFlight() && !(this instanceof Flyable)) {
            throw new FlightRequiredException(name, newLocation.name());
        }

        this.location = newLocation;

        notifyObservers(name + " переместился в " + newLocation.name());
    }

    @Override
    public void notifyObservers(String event) {
        System.out.println(event);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', location=" +
                location.name() + ", energy=" + "}";
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, location);
    }

    @Override
    public boolean equals(Object obj){
        if (this==obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Character character = (Character) obj;
        return Objects.equals(name, character.name) &&
                Objects.equals(location, character.location);
    }
}
