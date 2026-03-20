import entities.Entity;
import observer.Subscriber;

public abstract class Effect extends Subscriber {

    private String name;
    private String description;
    private Entity owner;
    private int stacks;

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
}
