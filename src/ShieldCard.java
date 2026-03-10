// package src;

import java.util.Random;

public class ShieldCard {

    public String name;
    private int cost;
    private int shieldBonus;
    private Random random;
    private Printer printer;

    // Construtor da carta de escudo
    public ShieldCard(int cost, int shieldBonus) {
        random = new Random();
        printer = new Printer();
        this.cost = cost;
        this.shieldBonus = shieldBonus;
        this.name = "Escudo";
    }

    // Dá um escudo ao herói
    public void use(Hero myPokemon) {
        if (myPokemon.getEnergy() >= cost) {
            shieldBonus = random.nextInt(8);
            myPokemon.addShield();
            printer.typingEffect("\n---> " + myPokemon.getName() + " ativou " + name + " e ganhou " + shieldBonus + " pontos de escudo!");
        } else {
            printer.typingEffect("\n---> Não há energia o suficiente para utilizar o escudo! Perdeu a vez");
        }
    }

    public int getCost(){
        return cost;
    }

    public int getShieldBonus(){
        return shieldBonus;
    }
}
