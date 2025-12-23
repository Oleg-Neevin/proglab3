package ru.oneevin.characters;

import ru.oneevin.interfaces.Flyable;
import ru.oneevin.interfaces.Gesturable;
import ru.oneevin.items.Broom;
import ru.oneevin.items.Item;
import ru.oneevin.items.WhiteCurtain;
import ru.oneevin.staff.FlightRequiredException;
import ru.oneevin.staff.Location;
import ru.oneevin.staff.Sound;
import ru.oneevin.staff.SoundType;

public class Witch extends Character implements Gesturable, Flyable {
    private boolean hasScarf;
    private boolean hasCloak;
    private boolean hasSoot;
    private Broom broom;
    
    public Witch(String name, Location location, Broom broom) {
        super(name, location);
        this.hasScarf = true;
        this.hasCloak = true;
        this.hasSoot = true;
        this.broom = broom;
    }
    
    @Override
    public void fly(Location destination) throws FlightRequiredException {
        if (broom == null || broom.getCondition() < 20) {
            throw new FlightRequiredException(name, destination.name());
        }
        System.out.println(name + " полетела к " + destination.name() + " на метле");
        this.location = destination;
        broom.deteriorate(5);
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
        System.out.println(name + " помахала рукой");

    }
    
    @Override
    public void smile() {
        if (random.nextInt(100) < 80) {
            System.out.println(name + " широко улыбнулась");
        } else {
            System.out.println(name + " злобно усмехнулась");
        }
    }
    
    public void lookIntoWindow(Location windowLocation) {
        System.out.println(name + " заглянула в окно " + windowLocation.name());
    }
    
    public Sound scream() {
        int volume = 8 + random.nextInt(3); // 8-10
        Sound scream = new Sound("душераздирающий крик ведьмы", SoundType.SCREAM, volume);
        System.out.println("Тишину вечера прорезал крик. Душераздирающий крик ведьмы (она хотела привлечь к себе внимание)");
        return scream;
    }
    
    public void removeScarf() {
        if (hasScarf) {
            this.hasScarf = false;
            System.out.println(name + " рывком сорвала с себя косынку");
        }
    }
    
    public void removeCloak() {
        if (hasCloak) {
            this.hasCloak = false;
            System.out.println(name + " сорвала с себя плащ");
        }
    }
    
    public void wipeSoot(Item cloth) {
        if (hasSoot) {
            this.hasSoot = false;
            System.out.println(name + " стерла " + cloth.getName() + " с лица сажу");
            if (cloth instanceof WhiteCurtain) {
                ((WhiteCurtain) cloth).makeDirty();
            }
        }
    }
    
    public boolean isInDisguise() {
        return hasScarf && hasCloak && hasSoot;
    }
}
