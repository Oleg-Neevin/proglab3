package ru.oneevin.items;

public class WhiteCurtain extends Item {
    private boolean isDirty;
    
    public WhiteCurtain(int condition, boolean isDirty) {
        super("белая гардина", condition);
        this.isDirty = isDirty;
    }
    
    public WhiteCurtain() {
        this(100, false);
    }
    
    public void makeDirty() {
        this.isDirty = true;
        deteriorate(20);
    }
    
    public boolean isDirty() {
        return isDirty;
    }
    
    @Override
    public String getDescription() {
        return (isDirty ? "грязная " : "") + name;
    }
}