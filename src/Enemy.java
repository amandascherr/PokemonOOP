package src;
import java.util.Random;

public class Enemy {

    public String name;
    public int life;
    public int shield;
    public int energy;
    public int maxEnergy;
    
    public Random random;
    
    public Enemy() {
        
        random = new Random();
        
    }

    // Processa o dano recebido
    public  void takeDamage(int damage) {
        if (damage > shield){
            shield = 0;
            damage -= shield;
            life -= damage;
        } else {
            shield -= damage;
        }
    }

    // Atualiza os status para um novo turno
    public void resetShift(){
        shield = 0;
        energy = maxEnergy;
    }

    // Dá um escudo ao inimigo
    public void getShield() {
        shield += 10;
        energy -= 4;
    }

    // Ataca o oponente
    public void attack(Hero opponent) {
        int damage = 5 + random.nextInt(6);
        energy -= 5;
        opponent.takeDamage(damage);
        System.out.println("\n---> " + name + " atacou e deu " + damage + " de dano!");
        if (damage == 10) {
            System.out.println("---> Dano crítico!");
        }
    }

    // Verifica se o inimigo ainda está vivo
    public boolean isAlive(Hero opponent) {
        if (life > 0) 
        {
            return true;
        }
        System.out.println("======= " + name + " desmaiou! " + opponent.name + " venceu a batalha! =======");
        return false;
    }
}
