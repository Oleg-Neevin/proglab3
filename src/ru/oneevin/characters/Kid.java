package ru.oneevin.characters;

import ru.oneevin.interfaces.Hearable;
import ru.oneevin.interfaces.Sightable;
import ru.oneevin.staff.Emotion;
import ru.oneevin.staff.Location;
import ru.oneevin.staff.Sound;
import ru.oneevin.staff.SoundType;


public class Kid extends Character implements Sightable, Hearable {
    private Emotion currentEmotion;
    
    public Kid(String name, Location location, Emotion emotion) {
        super(name, location);
        this.currentEmotion = emotion;
    }
    
    public Kid(String name, Location location) {
        this(name, location, Emotion.CALM);
    }

    @Override
    public void see(Character target) {
        System.out.println(name + " увидел " + target.getName());
        if (target instanceof Witch && random.nextInt(100) < 70) {
            changeEmotion(Emotion.SCARED);
        }
    }
    
    @Override
    public void hear(Sound sound) {
        if (sound.type() == SoundType.VOICE_HUM) {
            System.out.println("До " + name + " доносился " + sound.description());
        } else if (sound.type() == SoundType.SCREAM) {
            System.out.println(name + " услышал " + sound.description());
            if (sound.isLoud()) {
                changeEmotion(Emotion.SCARED);
            }
        }
    }
    
    public void changeEmotion(Emotion emotion) {
        this.currentEmotion = emotion;
        System.out.println(name + " теперь " + emotion.getDescription());
    }
    
    public Emotion getCurrentEmotion() {
        return currentEmotion;
    }
}
