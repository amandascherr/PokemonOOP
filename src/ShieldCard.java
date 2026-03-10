package src;

import java.util.Random;

public class ShieldCard {

    public String name;
    public int cost;
    public int shieldBonus;
    public Random random;
    private Printer printer;

    // Construtor da carta de escudo
    public ShieldCard() {
        random = new Random();
        printer = new Printer();
    }

    // Dá um escudo ao herói
    public void use(Hero myPokemon) {
        if (myPokemon.energy >= cost) {
            shieldBonus = random.nextInt(8);
            myPokemon.getShield();
            printer.typingEffect("\n---> " + myPokemon.name + " ativou " + name + " e ganhou " + shieldBonus + " pontos de escudo!");
        } else {
            printer.typingEffect("\n---> Não há energia o suficiente para utilizar o escudo! Perdeu a vez");
        }
    }
}
