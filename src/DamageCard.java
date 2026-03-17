import java.util.Random;

public class DamageCard extends Card {

    private int baseDamage;
    Random random;

    // Construtor da carta de dano
    public DamageCard(String name, int cost, int baseDamage){
        super(name);
        this.cost = cost;
        this.baseDamage = baseDamage;
        this.description = "Causa " + baseDamage + " de dano ao inimigo.s";
        random = new Random();
    }

    // Dá dano ao adversário
    @Override
    public void effect(Entity myPokemon, Entity enemy) {
        super.effect(myPokemon, enemy);
        if (myPokemon.getEnergy() >= cost) {
            myPokemon.setEnergy(myPokemon.getEnergy() - cost);
            int damage = baseDamage + random.nextInt(6);
            enemy.takeDamage(damage);
            if (damage == 10) {
                Printer.typingEffect("---> Dano crítico!\n");
            }
        } else {
            Printer.typingEffect("\n---> Não há energia o suficiente para utilizar este golpe! Perdeu a vez\n");
            myPokemon.setEnergy(0);
        }
    }

    @Override
    protected void printCardEffect(Entity myPokemon) {
        Printer.typingEffect("\n---> " + myPokemon.getName() + " usou " + name + " e deu " + baseDamage + " de dano!\n");
    }
}
