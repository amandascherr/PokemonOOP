package cards;
import entities.Entity;
import observer.Publisher;

/**
 * Classe abstrata que concentra elementos comuns entre todas as cartas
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
    /** Identificador da carta */
    protected int id;

    /**
     * Construtor da carta
     * 
     * @param name Nome da carta
     * @param cost Custo da carta
     * @param id Identificador da carta
     */   
    public Card(String name, int cost, int id) {
        this.name = name;
        this.cost = cost;
        this.id = id;
    }

    /**
     * Aplica a carta.
     * 
     * @param myPokemon Pokémon do jogador
     * @param enemy Inimigo alvo da carta
     * @param publisher Responsável por publicar mensagens
     */
    public void use(Entity myPokemon, Entity enemy, Publisher publisher){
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
     * Obtém o identificador de uma carta (Getter)
     * @return Identificador da carta
     */   
    public int getID() {
        return id;
    }

    /**
     * Define o nome de uma carta (Setter)
     * @param name Nome da carta
     */   
    public void setName(String name) {
        this.name = name;
    }
}
