package ru.oneevin.characters;

import ru.oneevin.interfaces.Flyable;
import ru.oneevin.interfaces.Gesturable;
import ru.oneevin.items.Broom;
import ru.oneevin.items.Item;
import ru.oneevin.staff.FlightRequiredException;
import ru.oneevin.staff.InvalidTransformationException;
import ru.oneevin.staff.Location;

public class Carlson extends Character implements Gesturable, Flyable {
    private final boolean canFly;
    
    public Carlson(String name, Location location, boolean canFly) {
        super(name, location);
        this.canFly = canFly;
    }
    
    public Carlson(String name, Location location) {
        this(name, location, true);
    }
    
    @Override
    public void fly(Location destination) throws FlightRequiredException {
        if (!canFly) {
            throw new FlightRequiredException(name, destination.name());
        }
        System.out.println(name + " полетел к " + destination.name() + " (моторчик: вжжж-вжжж!)");
        this.location = destination;
    }
    
    @Override
    public void moveTo(Location newLocation) throws FlightRequiredException {
        if (newLocation.requiresFlight()) {
            fly(newLocation);
        } else {
            super.moveTo(newLocation);
        }
    }
    
    @Override
    public void wave() {
        System.out.println(name + " помахал рукой");
    }
    
    @Override
    public void smile() {
        System.out.println(name + " широко улыбнулся");
    }

    public Witch disguiseAsWitch(Broom broom) {
        if (broom == null) {
            throw new InvalidTransformationException("отсутствует метла");
        }
        System.out.println(name + " превратился в ведьму");
        return new Witch("Ведьма", location, broom);
    }
    
    public void throwItems(Item... items) {
        for (Item item : items) {
            System.out.print(name + " швырнул " + item.getName());
            if (item instanceof Broom) {
                System.out.print(" и ведьминские одежды");
            }
            System.out.println(" Боссе под кровать");
        }
    }
}