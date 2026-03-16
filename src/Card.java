import java.util.Random;

public abstract class Card {

    protected String name;
    protected String description;
    protected int cost;
    protected int shieldBonus;

    private Random random;
    protected Printer printer;

    public Card() {
        random = new Random();
        printer = new Printer();
    }

    public abstract void effect(int value);

    public void use(Entity user) {
        int value = 5 + random.nextInt(6);
        printer.typingEffect(user.name + " used " + name);
        effect(value);
    }

    // Getters
    public int getCost(){
        return cost;
    }

    public int getShieldBonus(){
        return shieldBonus;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }
}
