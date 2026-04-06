package cards;
import entities.Entity;

/**
 * Classe abstrata que concentra elementos comum entre todas as cartas
 * 
 * @author Amanda Scherr
 * @version 1.0
 */
public abstract class Card {

    protected String name;
    protected String description;
    protected int cost;

    /**
     * Construtor da carta
     * 
     * @param name Nome da carta
     * @param cost Custo da carta
     */   
    public Card(String name, int cost) {
        this.name = name;
        this.cost = cost;
    }

    /**
     * Aplica a carta.
     * @param myPokemon Pokémon do jogador
     * @param enemy Inimigo alvo da carta
     */
    public void use(Entity myPokemon, Entity enemy){
        myPokemon.setEnergy(myPokemon.getEnergy() - cost);
        printCardEffect(myPokemon, enemy);
    }

    /**
     * Imprime a mensagem do efeito
     * 
     * @param myPokemon Pokémon do herói
     * @param target Inimigo alvo
     */   
    protected abstract void printCardEffect(Entity myPokemon, Entity enemy);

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
