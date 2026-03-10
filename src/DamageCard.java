package src;

import java.util.Random;

public class DamageCard {

    public String name;
    public int cost;
    public Random random;
    private Printer printer;

    // Construtor da carta de dano
    public DamageCard(){
        random = new Random();
        printer = new Printer();
    }

    // Dá dano ao adversário
    public void use(Hero myPokemon, Enemy enemy) {
        if (myPokemon.energy >= cost) {
            myPokemon.energy -= cost;
            int damage = 5 + random.nextInt(6);
            enemy.takeDamage(damage);
            printer.typingEffect("\n---> " + myPokemon.name + " usou " + name + " e deu " + damage + " de dano!\n");
            if (damage == 10) {
                printer.typingEffect("---> Dano crítico!\n");
            }
        } else {
            printer.typingEffect("\n---> Não há energia o suficiente para utilizar este golpe! Perdeu a vez\n");
        }
    }
}
