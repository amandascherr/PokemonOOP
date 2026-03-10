// package src;

import java.util.Random;

public class DamageCard {

    private String name;
    private int cost;
    private Random random;
    private Printer printer;

    // Construtor da carta de dano
    public DamageCard(int cost){
        random = new Random();
        printer = new Printer();
        this.cost = cost;
        this.name = "Atacar";
    }

    // Dá dano ao adversário
    public void use(Hero myPokemon, Enemy enemy) {
        if (myPokemon.getEnergy() >= cost) {
            myPokemon.setEnergy(myPokemon.getEnergy() - cost);
            int damage = 5 + random.nextInt(6);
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

    public int getCost(){
        return cost;
    }

    public void setName(String name) {
        this.name = name;
    }
}
