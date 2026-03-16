// package src;

import java.util.Random;

public class ShieldCard extends Card {

    // Construtor da carta de escudo
    public ShieldCard(int cost, int shieldBonus) {
        this.cost = cost;
        this.shieldBonus = shieldBonus;
        this.name = "Escudo";
    }

    // Dá um escudo ao herói
    public void effect(int shieldBonus, Hero myPokemon, Enemy enemy) {
        if (myPokemon.getEnergy() >= cost) {
            myPokemon.addShield(shieldBonus);
            printer.typingEffect("\n---> " + myPokemon.getName() + " ativou " + name + " e ganhou " + shieldBonus + " pontos de escudo!");
        } else {
            printer.typingEffect("\n---> Não há energia o suficiente para utilizar o escudo! Perdeu a vez");
            myPokemon.setEnergy(0);
        }
    }
}
