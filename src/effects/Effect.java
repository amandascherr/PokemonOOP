package effects;

import entities.Entity;
import observer.Subscriber;

public abstract class Effect extends Subscriber {

    private String name;
    protected String description;
    protected Entity owner;
    private int stacks;
    private int maxStacks;

    public Effect(String name, String description, Entity owner, int stacks) {
        this.name = name;
        this.description = description;
        this.owner = owner;
        this.maxStacks = stacks;
        this.stacks = maxStacks;
    }

    public String getString() {
        String model = "%s, %d";
        return String.format(model, name, stacks);
    }

    public int getStacks(){
        return stacks;
    }

    public  boolean  beNotified(String state){
        boolean zeroStacks = owner.effectUsed(this);
        return zeroStacks;
    }

    public void addStacks(int num){
        stacks += num;
        if (stacks > maxStacks) stacks = maxStacks;
    }

    public String getName(){
        return name;
    }
}
