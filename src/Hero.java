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

    // Inicia o turno do herói
    // Valores foram colocados só para exemplo
    public void resetShift(){
        shield = 0;
        energy = maxEnergy;
    }

    public void getShield() {
        if (energy > shieldCard.cost){
            shield += shieldCard.shield_bonus;
            energy -= shieldCard.cost;
        }
    }

    public boolean isAlive() {
        if (life > 0) 
        {
            return true;
        }
        return false;
    }
}
