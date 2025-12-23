package ru.oneevin.items;

public class Broom extends Item {
    public Broom(int condition) {
        super("метла", condition);
    }
    
    public Broom() {
        super("метла", 80);
    }
    
    @Override
    public String getDescription() {
        return name;
    }
}