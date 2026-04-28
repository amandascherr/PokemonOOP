package cards;
import entities.Entity;
import observer.Publisher;
import tools.Printer;

/**
 * Classe filha de Card para implementar o escudo
 * 
 * @author Amanda Scherr
 * @version 1.0
 */
public class ShieldCard extends Card {

    private int shieldBonus;

    /**
     * Construtor da carta de escudo
     * 
     * @param name Nome da carta
     * @param cost Custo da carta
     * @param id Identificador da carta
     * @param shieldBonus Bônus de escudo fornecido
     */   
    public ShieldCard(String name, int cost, int id, int shieldBonus) {
        super(name, cost, id);
        this.shieldBonus = shieldBonus;
        this.description = "Cria um Escudo";
    }

    /**
     * Usa a carta, atribuindo escudo ao herói
     * 
     * @param myPokemon Pokémon do herói
     * @param enemy Inimigo alvo
     */   
    @Override
    public void use(Entity myPokemon, Entity enemy, Publisher publisher) {
        if (myPokemon.getEnergy() >= cost) {
            myPokemon.addShield(shieldBonus);
            // Mantém o texto escrito para cada carta.
            super.use(myPokemon, enemy, publisher);
        } else {
            Printer.typingEffect("\n---> Não há energia o suficiente para utilizar o escudo! Perdeu a vez", 30);
            myPokemon.setEnergy(0);
        }

    }

    /**
     * Obtém o bônus de escudo da entidade (Getter)
     * @return Bônus de escudo da entidade
     */   
    public int getShieldBonus(){
        return shieldBonus;
    }

    /**
     * Imprime o efeito da carta
     * 
     * @param myPokemon Pokémon do herói
     * @param target Inimigo alvo
     */   
    @Override
    protected void printCardEffect(Entity myPokemon, Entity target) {
        Printer.typingEffect("\n---> " + myPokemon.getName() + " ativou Proteger e ganhou " + shieldBonus + " pontos de escudo!\n", 30);
    }

}
