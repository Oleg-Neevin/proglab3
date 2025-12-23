package ru.oneevin.interfaces;

public interface Observable {
    void notifyObservers(String event);
}