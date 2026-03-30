package effects;

import entities.Entity;
import observer.Subscriber;

public abstract class Effect extends Subscriber {

    private String name;
    protected String description;
    protected Entity owner;
    protected int stacks;

    public Effect(String name, String description, Entity owner, int stacks) {
        this.name = name;
        this.description = description;
        this.owner = owner;
        this.stacks = stacks;
    }

    public String getString() {
        String model = "%s, %d";
        return String.format(model, name, stacks);
    }

    public int getStacks(){
        return stacks;
    }

    public abstract boolean  beNotified();

    public void addStacks(int num){
        stacks += num;
    }

    public String getName(){
        return name;
    }
}
