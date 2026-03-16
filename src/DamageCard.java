

public class DamageCard extends Card {

    private int damage;

    // Construtor da carta de dano
    public DamageCard(int cost, int damage){
        this.cost = cost;
        this.name = "Atacar";
        this.damage = damage;
    }

    // Dá dano ao adversário
    @Override
    public void effect(Entity myPokemon, Entity enemy) {
        super.effect(myPokemon, enemy);
        if (myPokemon.getEnergy() >= cost) {
            myPokemon.setEnergy(myPokemon.getEnergy() - cost);
            enemy.takeDamage(damage);
            printer.typingEffect("\n---> " + myPokemon.getName() + " usou " + name + " e deu " + damage + " de dano!\n");
            if (damage == 10) {
                printer.typingEffect("---> Dano crítico!\n");
            }
        } else {
            printer.typingEffect("\n---> Não há energia o suficiente para utilizar este golpe! Perdeu a vez\n");
            myPokemon.setEnergy(0);
        }
    }

    @Override
    protected void printCardEffect() {
        System.out.println("DAno dado");
    }
}
