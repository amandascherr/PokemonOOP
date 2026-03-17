import java.util.Random;

public class DamageCard extends Card {

    private int baseDamage;
    Random random;

    private int finalDamage;

    // Construtor da carta de dano
    public DamageCard(String name, int cost, int baseDamage, int amount){
        super(name);
        this.cost = cost;
        this.baseDamage = baseDamage;
        this.amount = amount;
        this.description = "Causa " + baseDamage + " + um adicional de 0 a 5 de dano ao inimigo";
        random = new Random();
    }

    // Dá dano ao adversário
    @Override
    public void use(Entity myPokemon, Entity enemy) {
        if (myPokemon.getEnergy() >= cost) {
            myPokemon.setEnergy(myPokemon.getEnergy() - cost);
            int bonus = random.nextInt(6);
            finalDamage = baseDamage + bonus;
            enemy.takeDamage(finalDamage);
            super.use(myPokemon, enemy);

            if (bonus == 5) {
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
