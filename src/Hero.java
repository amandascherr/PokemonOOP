package src;

import java.util.Random;

public class Hero {

    public String name;
    public int life;
    public int shield;
    public int energy;
    public int maxEnergy;
    
    public DamageCard damageCard;
    public ShieldCard shieldCard;
    public Random random;

    public Hero(){
        random = new Random();
        damageCard = new DamageCard();
        shieldCard = new ShieldCard();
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

    // Dá um escudo ao pokemon
    public void getShield() {
        if (energy > shieldCard.cost){
            shield += shieldCard.shield_bonus;
            energy -= shieldCard.cost;
        }
    }

    // Verifica se o pokemon está vivo
    public boolean isAlive(Enemy enemy) {
        if (life > 0) 
        {
            return true;
        }
        System.out.println("======= " + name + " desmaiou! " + enemy.name + " venceu a batalha! =======");
        return false;
    }
}
