package cards;
import entities.Entity;
import tools.Printer;

public class ShieldCard extends Card {

    private int shieldBonus;

    // Construtor da carta de escudo
    public ShieldCard(String name, int cost, int shieldBonus) {
        super(name);
        this.cost = cost;
        this.shieldBonus = shieldBonus;
        this.description = "Concebe " + shieldBonus + " de escudo ao herói";
    }

    // Dá um escudo ao herói
    @Override
    public void use(Entity myPokemon, Entity enemy) {
        if (myPokemon.getEnergy() >= cost) {
            myPokemon.addShield(shieldBonus, cost);
            // Mantém o texto escrito para cada carta.
            super.use(myPokemon, enemy);
        } else {
            Printer.typingEffect("\n---> Não há energia o suficiente para utilizar o escudo! Perdeu a vez", 30);
            myPokemon.setEnergy(0);
        }
    }

    // Getter
    public int getShieldBonus(){
        return shieldBonus;
    }

    // Imprime o efeito da carta
    @Override
    protected void printCardEffect(Entity myPokemon) {
        Printer.typingEffect("\n---> " + myPokemon.getName() + " ativou Proteger e ganhou " + shieldBonus + " pontos de escudo!\n", 30);
    }

}
