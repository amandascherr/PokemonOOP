package entities;
import java.util.Random;

import effects.Poison;
import observer.Publisher;
import tools.Printer;

public class Enemy extends Entity{
    
    private Random random;
    public int decision;
    public String mainAttack;
    
    public Enemy(String name, int life, int maxEnergy, String mainAttack, String color) {
        super(name, life, maxEnergy, color);
        random = new Random();
        this.mainAttack = mainAttack;
    }

    // Ataca o oponente
    public void attack(Entity opponent, String move, int damage) {
        double multiplier = 1 + random.nextDouble(0.6);
        int finalDamage = (int) Math.round(damage * multiplier);
        opponent.takeDamage(finalDamage);
        Printer.typingEffect("\n---> " + name + " usou " + move + " e deu " + finalDamage + " de dano em " + opponent.name + "\n", 40);
        if (multiplier == 1.5) {
            Printer.typingEffect("---> Dano crítico!\n", 30);
        }
        System.out.println();
    }

    // Decide previamente o seu próximo movimento
    public void decideNextMove() {
        decision = random.nextInt(5);
        if (decision == 4) {
            Printer.typingEffect(name + " pretende usar Veneno e dar 3 de dano por partida pelas próximas 3 partidas\n", 30);
        } else if (decision == 3) {
            Printer.typingEffect(name + " pretende usar Proteger e ganhar 6 de escudo + Usar Ataque Rápido e causar 3 de dano + multiplicador de até 1.5x\n", 30);
        } else if (decision == 2){
            Printer.typingEffect(name + " pretende usar Poison e envenenar o Adversário!\n", 30);
        } else {
            Printer.typingEffect(name + " pretende usar " + mainAttack + " e causar 8 de dano + multiplicador de até 1.5x\n", 30);
        
    }
}

    public void enemyPoisonPlayer(Hero myPokemon, Publisher publisher){
        Poison poisonEffect = new Poison("Paralyze", "Veneno causou 4 de dano", myPokemon, 2, 4);
        boolean stacked = myPokemon.applyEffect(poisonEffect);
        if(stacked == false){
        publisher.subscribe(poisonEffect);
        }

    }
    
}
