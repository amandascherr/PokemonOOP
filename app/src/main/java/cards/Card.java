package cards;
import entities.Entity;

/**
 * Classe abstrata que concentra elementos comum entre todas as cartas
 * 
 * @author Amanda Scherr
 * @version 1.0
 */
public abstract class Card {

    /** Nome da carta */
    protected String name;
    /** Descrição do efeito da carta */
    protected String description;
    /** Custo para usar a carta */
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
     * @param enemy Inimigo alvo
     */   
    protected abstract void printCardEffect(Entity myPokemon, Entity enemy);

    /**
     * Obtém o custo de uma carta (Getter)
     * @return Custo da carta
     */   
    public int getCost() {
        return cost;
    }
    
    /**
     * Obtém a descrição de uma carta (Getter)
     * @return Descrição da carta
     */   
    public String getDescription() {
        return description;
    }

    /**
     * Obtém o nome de uma carta (Getter)
     * @return Nome da carta
     */   
    public String getName() {
        return name;
    }


    /**
     * Define o nome de uma carta (Setter)
     * @param name Nome da carta
     */   
    public void setName(String name) {
        this.name = name;
    }
}
