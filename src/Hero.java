// package src;

public class Hero {

    private String name;
    private int life;
    private int shield;
    private int energy;
    private int maxEnergy;
    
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

    // Getters
    public String getName() {
        return name;
    }

    public int getLife(){
        return life;
    }

    public int getShield(){
        return shield;
    }

    public int getMaxEnergy(){
        return maxEnergy;
    }

    public int getEnergy(){
        return energy;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setLife(int life){
        this.life = life;
    }

    public void setMaxEnergy(int maxEnergy){
        this.maxEnergy = maxEnergy;
    }

    public void setEnergy(int energy){
        this.energy = energy;
    }
}
