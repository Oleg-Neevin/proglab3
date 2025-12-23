package ru.oneevin.items;

import java.util.Objects;

public abstract class Item {
    protected String name;
    protected int condition;
    
    public Item(String name, int condition) {
        this.name = name;
        this.condition = Math.max(0, Math.min(100, condition));
    }
    
    public Item(String name) {
        this(name, 100);
    }
    
    public String getName() {
        return name;
    }
    
    public int getCondition() {
        return condition;
    }

    public void deteriorate(int amount) {
        this.condition = Math.max(0, this.condition - amount);
    }

    public abstract String getDescription();

    @Override
    public String toString() {
        return getDescription() + " (состояние: " + condition + "%)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return condition == item.condition && Objects.equals(name, item.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, condition);
    }
}