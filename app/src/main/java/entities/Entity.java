package entities;
import effects.Effect;
import java.util.ArrayList;

public abstract class Entity {

    protected String name;
    protected int life;
    protected int maxLife;
    protected int shield;
    protected int energy;
    protected int maxEnergy;
    protected ArrayList<Effect> effects;
    protected String color;
    
    protected String reset = "\u001B[0m";
    
    protected String entityState;
    public boolean alive;

    public Entity(String name, int life, int maxEnergy, String color) {
        this.name = name;
        this.life = life;
        this.maxLife = life;
        this.maxEnergy = maxEnergy;
        this.alive = true;
        this.color = color;
        effects = new ArrayList<Effect>();
        entityState = "normal";
    }

    // Processa o dano recebido
    public void takeDamage(int damage) {
        if (damage > shield){
            damage -= shield;
            shield = 0;
            life -= damage;
        } else {
            shield -= damage;
        }
        isAlive();
    }

    // Dá um escudo à entidade
    public void addShield(int shieldBonus) {
        shield += shieldBonus;
    }

    // Aplica um efeito à entidade
    public boolean applyEffect(Effect effect) {
        for (Effect e : effects) {
            if (e.getName().equals(effect.getName())){
                e.addStacks(effect.getStacks());
                return true;
            }
        }
        effects.add(effect);
        return false;
    }
    

    /*
        É chamado sempre que um efeito é aplicado na entidade.

        @param effect é o efeito aplicado
    */
    public boolean effectUsed(Effect effect){
        for (Effect e : effects) {
            if (e.getName().equals(effect.getName())){
                e.addStacks(-1);
                if(e.getStacks() == 0){ 
                    effects.remove(e);
                    return true;
                }
                return false;
            }
        }

        return false;
    }

    /*
        Gera uma barra de vida para cada entidade
    */
    public String getHealthBar() {
        double percentage = (double)life / (double) maxLife;
        int stillFull = (int) (percentage * 20.0);
        String hpBar = "";

        for (int i = 0; i < 20; i++) {
            if (i <= stillFull) {
                hpBar = hpBar + "█";
            } else {
                hpBar = hpBar + "░";
            }
        }

        String preset = "♥︎: [ " + hpBar + "] (" + life + "/" + maxLife + ")";
        if (shield != 0) {
            preset = preset + " + " + shield + "🛡️";
        }

        return preset;
    }

    /*
        Prepara a entidade para o começo do seu turno
    */
    public void resetShift(){
        shield = 0;
        energy = maxEnergy;
    }

    /*
        Verifica se a entidade está viva    
    */
    public boolean isAlive() {
        if (life > 0) 
        {
            return true;
        }
        alive = false;
        return false;
    }
    
    // Getters
    public String getName() {
        return name;
    }

    public String getColoredName() {
        return color + name + reset;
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

    public String getState(){
        return entityState;
    }

    public void setEntityState(String entityState){
        this.entityState = entityState;
    }

}
