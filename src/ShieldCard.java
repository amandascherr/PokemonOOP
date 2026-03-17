// package src;

public class ShieldCard extends Card {

    private int shieldBonus;

    // Construtor da carta de escudo
    public ShieldCard(String name, int cost, int shieldBonus, int amount) {
        super(name);
        this.cost = cost;
        this.shieldBonus = shieldBonus;
        this.amount = amount;
        this.description = "Concebe " + shieldBonus + " + um adicional aleatório ao herói";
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

    public int getShieldBonus(){
        return shieldBonus;
    }

    //MUDAR PRA DEIXAR BONITO
    @Override
    protected void printCardEffect(Entity myPokemon) {
        Printer.typingEffect("\n---> " + myPokemon.getName() + " ativou Proteger e ganhou " + shieldBonus + " pontos de escudo!\n", 30);
    }

}
