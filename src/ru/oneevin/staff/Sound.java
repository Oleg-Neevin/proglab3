package ru.oneevin.staff;

public record Sound(String description, SoundType type, int volume) {
    public Sound(String description, SoundType type) {
        this(description, type, 5);
    }

    public boolean isLoud() {
        return volume > 7;
    }
}
