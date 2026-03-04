package src;

public class Hero {

    public String name;
    public int life;
    public int shield;

    public int energy;
    
    public DamageCard dmg_card;
    public ShieldCard shield_card;

    public Hero(){

        dmg_card = new DamageCard();
        shield_card = new ShieldCard();
    }

    public  void takeDamage(int damage) {
        // Processa o dano recebido
        if (damage > shield){
            shield = 0;
            damage -= shield;
            life -= damage;
        } else {
            shield -= damage;
        }
    }

    public void init_turn(){
        // Inicia o turno do herói
        // Valores foram colocados só para exemplo
        shield = 0;
        energy = 100;
    }
    public  void getShield() {
        if (energy > shield_card.cost){
            shield += shield_card.shield_bonus;
            energy -= shield_card.cost;
        }
    }

    public boolean isAlive(String[] args) {
        if (life > 0) 
        {
            return true;
        }
        return false;
    }
}
