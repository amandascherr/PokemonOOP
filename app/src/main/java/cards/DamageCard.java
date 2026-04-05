package cards;
import entities.Entity;
import java.util.Random;
import tools.Printer;

public class DamageCard extends Card {

    private int baseDamage;
    Random random;

    private int finalDamage;

    // Construtor da carta de dano
    public DamageCard(String name, int cost, int baseDamage){
        super(name, cost);
        this.baseDamage = baseDamage;
        this.description = "Inflige Dano";
        random = new Random();
    }

    /*
    
        Causa dano ao adversário

        @param myPokemno player que vai usar a carta
        @param enemy Inimigo que receberá o dano
    */
    @Override
    public void use(Entity myPokemon, Entity enemy) {
        if (myPokemon.getEnergy() >= cost) {
            double multiplier = 1 + random.nextDouble(0.6);
            finalDamage = (int) Math.round(baseDamage * multiplier);
            enemy.takeDamage(finalDamage);
            super.use(myPokemon, enemy);

            if (multiplier == 1.5) {
                Printer.typingEffect("---> Dano crítico!\n", 30);
            }

            finalDamage = 0;
        } else {
            Printer.typingEffect("\n---> Não há energia o suficiente para utilizar este golpe! Perdeu a vez\n", 30);
            myPokemon.setEnergy(0);
        }
    }

    
    @Override
    protected void printCardEffect(Entity myPokemon, Entity target) {
        Printer.typingEffect("\n---> " + myPokemon.getName() + " usou " + name + " e deu " + finalDamage + " de dano em " + target.getName() + "!\n", 30);
    }
}
