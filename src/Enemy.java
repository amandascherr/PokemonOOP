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

    // Inicia o turno do herói
    // Valores foram colocados só para exemplo
    public void resetShift(){
        shield = 0;
        energy = maxEnergy;
    }

    // public void getShield() {
    //     if (energy > shieldCard.cost){
    //         shield += shieldCard.shield_bonus;
    //         energy -= shieldCard.cost;
    //     }
    // }

    public void attack(Enemy self, Hero opponent) {
        int damage = random.nextInt(10);
        opponent.takeDamage(damage);
        System.out.println("---> " + self.name + " atacou e deu " + damage + "de dano!");
    }

    public boolean isAlive() {
        if (life > 0) 
        {
            return true;
        }
        return false;
    }
}
