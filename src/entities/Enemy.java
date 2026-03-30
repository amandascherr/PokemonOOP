package entities;
import java.util.Random;
import tools.Printer;

public class Enemy extends Entity{
    
    private Random random;
    public int decision;
    public String mainAttack;
    
    public Enemy(String name, int life, int maxEnergy, String mainAttack) {
        super(name, life, maxEnergy);
        random = new Random();
        this.mainAttack = mainAttack;
    }

    // Ataca o oponente
    public void attack(Hero opponent, String move, int damage) {
        double multiplier = 1 + random.nextDouble(0.6);
        int finalDamage = (int) Math.round(damage * multiplier);
        opponent.takeDamage(finalDamage);
        Printer.typingEffect("\n---> " + name + " usou " + move + " e deu " + finalDamage + " de dano!\n", 40);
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
        } else {
            Printer.typingEffect(name + " pretende usar " + mainAttack + " e causar 8 de dano + multiplicador de até 1.5x\n", 30);
        }
    }
}
