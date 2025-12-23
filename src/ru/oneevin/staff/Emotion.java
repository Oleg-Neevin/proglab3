package ru.oneevin.staff;

public enum Emotion {
    CALM("спокоен"),
    SCARED("напуган"),
    RELIEVED("облегчён"),
    HAPPY("счастлив");
    
    private final String description;
    
    Emotion(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
}
