package ru.oneevin.staff;

public class InvalidTransformationException extends RuntimeException {
    private final String reason;
    
    public InvalidTransformationException(String reason) {
        super();
        this.reason = reason;
    }
    
    @Override
    public String getMessage() {
        return "Невозможно выполнить трансформацию: " + reason;
    }
}