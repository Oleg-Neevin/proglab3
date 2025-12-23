package ru.oneevin.interfaces;

import ru.oneevin.staff.FlightRequiredException;
import ru.oneevin.staff.Location;

public interface Flyable {
    void fly(Location destination) throws FlightRequiredException;
}