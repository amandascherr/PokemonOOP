// package src;

import java.util.Random;

public class DamageCard extends Card {

    // Construtor da carta de dano
    public DamageCard(int cost){
        this.cost = cost;
        this.name = "Atacar";
    }

    // Dá dano ao adversário
    public void effect(int damage, Hero myPokemon, Enemy enemy) {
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
}
