import java.util.Random;

public class DamageCard extends Card {

    private int baseDamage;
    Random random;

    private int finalDamage;

    // Construtor da carta de dano
    public DamageCard(String name, int cost, int baseDamage){
        super(name);
        this.cost = cost;
        this.baseDamage = baseDamage;
        this.description = "Causa " + baseDamage + " + um adicional aleatório de dano ao inimigo";
        random = new Random();
    }

    // Dá dano ao adversário
    @Override
    public void use(Entity myPokemon, Entity enemy) {
        if (myPokemon.getEnergy() >= cost) {
            myPokemon.setEnergy(myPokemon.getEnergy() - cost);
            finalDamage = baseDamage + random.nextInt(6);
            enemy.takeDamage(finalDamage);
            super.use(myPokemon, enemy);

            if (finalDamage == 10) {
                Printer.typingEffect("---> Dano crítico!\n", 30);
            }

            finalDamage = 0;
        } else {
            Printer.typingEffect("\n---> Não há energia o suficiente para utilizar este golpe! Perdeu a vez\n", 30);
            myPokemon.setEnergy(0);
        }
    }

    @Override
    protected void printCardEffect(Entity myPokemon) {
        Printer.typingEffect("\n---> " + myPokemon.getName() + " usou " + name + " e deu " + finalDamage + " de dano!\n", 30);
    }
}
