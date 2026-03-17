// package src;
import java.util.Random;

public class Enemy extends Entity{
    
    private Random random;
    
    public Enemy() {
        random = new Random();
    }


    // Ataca o oponente
    public void attack(Hero opponent) {
        int damage = 5 + random.nextInt(6);
        energy -= 5;
        opponent.takeDamage(damage);
        Printer.typingEffect("\n---> " + name + " atacou e deu " + damage + " de dano!\n", 30);
        if (damage == 10) {
            Printer.typingEffect("---> Dano crítico!\n", 30);
        }
        System.out.println();
    }
}
