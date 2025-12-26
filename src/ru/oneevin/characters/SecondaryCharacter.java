package ru.oneevin.characters;

import ru.oneevin.interfaces.Hearable;
import ru.oneevin.staff.Location;
import ru.oneevin.staff.Sound;
import ru.oneevin.staff.SoundType;

public class SecondaryCharacter extends Character implements Hearable {
    private boolean isTalking;
    
    public SecondaryCharacter(String name, Location location) {
        super(name, location);
        this.isTalking = false;
    }

    public void startTalking() {
        this.isTalking = true;
    }
    
    public void stopTalking() {
        if (isTalking) {
            this.isTalking = false;
            System.out.println("Гул голосов смолк в " + this.location.name());
        }
    }
    
    public Sound talk(SecondaryCharacter other) {
        this.isTalking = true;
        other.startTalking();
        int volume = 3 + random.nextInt(3);
        return new Sound("ровный гул голосов", SoundType.VOICE_HUM, volume);
    }
    
    @Override
    public void hear(Sound sound) {
        if (sound.type() == SoundType.SCREAM && sound.isLoud()) {
            stopTalking();
        }
    }
}
