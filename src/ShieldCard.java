// package src;

public class ShieldCard extends Card {

    private int shieldBonus;

    // Construtor da carta de escudo
    public ShieldCard(int cost, int shieldBonus) {
        this.cost = cost;
        this.shieldBonus = shieldBonus;
        this.name = "Escudo";
    }

    // Dá um escudo ao herói
    public void effect(Entity myPokemon, Entity enemy) {
        if (myPokemon.getEnergy() >= cost) {
            myPokemon.addShield(shieldBonus, cost);
            super.effect(myPokemon, enemy);
        } else {
            printer.typingEffect("\n---> Não há energia o suficiente para utilizar o escudo! Perdeu a vez");
            myPokemon.setEnergy(0);
        }
    }

    public int getShieldBonus(){
        return shieldBonus;
    }

    //MUDAR PRA DEIXAR BONITO
    @Override
    protected void printCardEffect(Entity myPokemon) {
        printer.typingEffect("\n---> " + myPokemon.getName() + " ativou Proteger e ganhou " + shieldBonus + " pontos de escudo!\n");
    }

}
