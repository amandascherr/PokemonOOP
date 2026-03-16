// package src;
import java.util.Random;

public class Enemy extends Entity{
    
    private Random random;
    private Printer printer;
    
    public Enemy() {
        random = new Random();
    }


    // Ataca o oponente
    public void attack(Hero opponent) {
        int damage = 5 + random.nextInt(6);
        energy -= 5;
        opponent.takeDamage(damage);
        printer.typingEffect("\n---> " + name + " atacou e deu " + damage + " de dano!\n");
        if (damage == 10) {
            printer.typingEffect("---> Dano crítico!\n");
        }
        System.out.println();
    }

    // Verifica se o inimigo ainda está vivo
    public boolean isAlive(Hero opponent) {
        if (life > 0) 
        {
            return true;
        }
        return false;
    }

}
