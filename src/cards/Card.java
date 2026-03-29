package cards;
import entities.Entity;
import java.util.Random;

public abstract class Card {

    protected String name;
    protected String description;
    protected int cost;

    private Random random;

    // Construtor da carta
    public Card(String name, int cost) {
        this.name = name;
        this.cost = cost;
        random = new Random();
    }

    // Usa o efeito da carta
    public void use(Entity myPokemon, Entity enemy){
        myPokemon.setEnergy(myPokemon.getEnergy() - cost);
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
}
