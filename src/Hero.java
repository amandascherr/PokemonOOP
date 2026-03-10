// package src;

public class Hero {

    public String name;
    private int life;
    private int shield;
    private int energy;
    public int maxEnergy;
    
    public DamageCard damageCard;
    public ShieldCard shieldCard;

    public Hero(){
        damageCard = new DamageCard(5);
        shieldCard = new ShieldCard(4, 3);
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
    public void addShield() {
        shield += shieldCard.getShieldBonus();
        energy -= shieldCard.getCost();
    }

    // Verifica se o pokemon está vivo
    public boolean isAlive(Enemy enemy) {
        if (life > 0) 
        {
            return true;
        }
        return false;
    }

    public int getLife(){
        return life;
    }

    public int getShield(){
        return shield;
    }

    public void setLife(int life){
        if(life <= 0) this.life = 0;
        this.life = life;
    }

    public int getEnergy(){
        return energy;
    }

    public void setEnergy(int energy){
        if (energy >= maxEnergy) this.energy = maxEnergy;
        this.energy = energy;
    }


}
