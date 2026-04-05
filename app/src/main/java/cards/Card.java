package cards;
import entities.Entity;

public abstract class Card {

    protected String name;
    protected String description;
    protected int cost;

    // Construtor da carta
    public Card(String name, int cost) {
        this.name = name;
        this.cost = cost;
    }

    /*
        Aplica a carta.
        @param mypokemon é o herói, o player.
        @param enemy é a entidade a receber o uso da carta
    */
    public void use(Entity myPokemon, Entity enemy){
        myPokemon.setEnergy(myPokemon.getEnergy() - cost);
        printCardEffect(myPokemon, enemy);
        


    }

    /*
        Mostra na tela o uso da carta.
    */
    protected abstract void printCardEffect(Entity myPokemon, Entity enemy);

    /*
        Verifica se a carta pode ser usada
    */

   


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
