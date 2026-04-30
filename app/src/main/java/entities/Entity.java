package entities;
import effects.Effect;
import java.util.ArrayList;

/**
 * Classe abstrata responsável por centralizar métodos e variáveis comuns entre entidades
 * 
 * @author Amanda Scherr
 * @version 1.0
 */
public abstract class Entity {

    /** Nome da entidade */
    protected String name;
    /** Pontos de vida atuais da entidade */
    protected int life;
    /** Pontos de vida máximos da entidade */
    protected int maxLife;
    /** Pontos de escudo da entidade */
    protected int shield;
    /** Energia atual da entidade */
    protected int energy;
    /** Energia máxima da entidade */
    protected int maxEnergy;
    /** Lista de efeitos aplicados à entidade */
    protected ArrayList<Effect> effects;
    /** Cor do nome da entidade */
    protected String color;
    /** Efeitos da entidade */
    protected String entityState;
    /** Se a entidade está viva (true) ou não (false) */
    public boolean alive;

    /**
     * Construtor da entidade
     * 
     * @param name Nome da entidade
     * @param life Vida inicial da entidade
     * @param maxEnergy Energia máxima da entidade
     * @param color Cor no nome da entidade
     */   
    public Entity(String name, int life, int maxEnergy, String color) {
        this.name = name;
        this.life = life;
        this.maxLife = life;
        this.maxEnergy = maxEnergy;
        this.energy = maxEnergy;
        this.alive = true;
        this.color = color;
        effects = new ArrayList<Effect>();
        entityState = "normal";
    }

    /**
     * Recebe um dano
     * 
     * @param damage Dano a ser recebido
     */   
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

    /**
     * Adiciona escudo à entidade
     * 
     * @param shieldBonus Bônus de escudo a ser recebido
     */   
    public void addShield(int shieldBonus) {
        shield += shieldBonus;
    }

    /**
     * Aplica um efeito à entidade
     * 
     * @param effect Efeito a ser aplicado à entidade
     * @return False, se a entidade ainda não tem o efeito a ser aplicado; True, se já tiver o efeito
     */   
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
    

    /**
     * Contabiliza que um acúmulo do efeito foi utilizado na entidade
     * 
     * @param effect Efeito aplicado
     * @return False, se a entidade ainda não tem o efeito sendo usado; True, se já tiver o efeito 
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

    /**
     * Gera uma barra de vida que pode ser impressa no terminal
     * 
     * @return String que representa a barra de vida da entidade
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

        String preset = "♥︎ |" + hpBar + "| (" + life + "/" + maxLife + ")";
        if (shield != 0) {
            preset = preset + " +" + shield + "🛡️";
        }
        return preset;
    }

    /**
     * Reinicia os status de uma entidade antes de um turno
     */   
    public void resetShift(){
        shield = 0;
        energy = maxEnergy;
    }

    /**
     * Verifica se a entidade está viva
     * 
     * @return True, se estiver viva; False, se estiver derrotada
     */   
    public boolean isAlive() {
        if (life > 0) 
        {
            return true;
        }
        alive = false;
        return false;
    }
    
    /**
     * Obtém o nome da entidade (Getter)
     * @return Nome da entidade
     */   
    public String getName() {
        return name;
    }

    /**
     * Obtém o nome colorido da entidade (Getter)
     * @return Nome colorido da entidade
     */   
    public String getColoredName() {
        return color + name + "\u001B[0m";
    }

    /**
     * Obtém a vida da entidade (Getter)
     * @return Vida da entidade
     */   
    public int getLife(){
        return life;
    }

    /**
     * Obtém o escudo da entidade (Getter)
     * @return Escudo da entidade
     */   
    public int getShield(){
        return shield;
    }

    /**
     * Obtém a energia máxima da entidade (Getter)
     * @return Energia máxima da entidade
     */   
    public int getMaxEnergy(){
        return maxEnergy;
    }

    /**
     * Obtém a energia da entidade (Getter)
     * @return Energia da entidade
     */   
    public int getEnergy(){
        return energy;
    }
        
    /**
     * Obtém o estado da entidade (Getter)
     * @return Estado da entidade
     */   
    public String getState(){
        return entityState;
    }

    /**
     * Define o nome de uma entidade (Setter)
     * @param name Nome da entidade
     */   
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Define a vida de uma entidade (Setter)
     * @param life Vida da entidade
     */   
    public void setLife(int life){
        this.life = life;
        if (life > maxLife) {
            this.life = maxLife;
        }
        isAlive();
    }

    /**
     * Define a vida máxima de uma entidade (Setter)
     * @param maxEnergy Vida máxima da entidade
     */   
    public void setMaxEnergy(int maxEnergy){
        this.maxEnergy = maxEnergy;
    }

    /**
     * Define a energia de uma entidade (Setter)
     * @param energy Energia da entidade
     */   
    public void setEnergy(int energy){
        this.energy = energy;
    }

    /**
     * Define o estado de uma entidade (Setter)
     * @param entityState Estado da entidade
     */   
    public void setEntityState(String entityState){
        this.entityState = entityState;
    }

    /**
     * Aumenta o máximo de vida da entidade
     * @param addFactor Vida a ser adicionada
     */   
    public void addMaxLife(int addFactor){
        this.maxLife += addFactor;
    }

    /**
     * Retorna uma ArrayList com o nome dos efeitos na entidade.
     * @return o  Nome dos Efeitos.
     */
    public ArrayList<String> getEffectsName(){
        ArrayList<String> copy = new ArrayList<String>();
        for (int i = 0; i < effects.size(); i++){
            copy.add(effects.get(i).getName());
        }
        return copy;
    }
    /**
     * Retorna o tamanho da lista de effects.
     * @return O numero de efeitos.
     */
    public int getNumOfEffects(){
        return effects.size();
    }

}
