import java.util.Random;

public abstract class Card {

    protected String name;
    protected String description;
    protected int cost;
    protected int amount;

    private Random random;

    public Card(String name, int amount) {
        this.name = name;
        random = new Random();
        this.amount = amount;
    }

    public void use(Entity myPokemon, Entity enemy){
        printCardEffect(myPokemon);
    }

    protected abstract void printCardEffect(Entity myPokemon);

    // Getters
    public int getCost() {
        return cost;
    }

    public String getDescription() {
        return description;
    }

    public String getName() {
        return name;
    }
    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public int getAmount(){
        return amount;
    }
}
