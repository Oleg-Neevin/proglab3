package ru.oneevin.staff;

public class FlightRequiredException extends Exception {
    private final String characterName;
    private final String locationName;
    
    public FlightRequiredException(String characterName, String locationName) {
        super();
        this.characterName = characterName;
        this.locationName = locationName;
    }
    
    @Override
    public String getMessage() {
        return String.format("%s не может переместиться в %s - требуется навык полёта!",
                characterName, locationName);
    }
}

