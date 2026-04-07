package effects;

import entities.Entity;
import observer.Subscriber;

/**
 * Classe abstrata para unificar métodos comuns entre efeitos, extende de Subscriber
 * 
 * @author Matheus Oliveira
 * @version 1.0
 */
public abstract class Effect extends Subscriber {

    /** Nome do efeito */
    private String name;
    /** Descrição do efeito */
    protected String description;
    /** Entidade possuidora do efeito */
    protected Entity owner;
    /** Número de acúmulos do efeito */
    private int stacks;
    /** Máximo de acúmulos do efeito */
    private int maxStacks;

    /**
     * Construtor do efeito
     * 
     * @param name Nome do efeito
     * @param description Descrição do efeito
     * @param owner Entidade possuidora do efeito
     * @param stacks Número de acúmulos do efeito
     */   
    public Effect(String name, String description, Entity owner, int stacks) {
        this.name = name;
        this.description = description;
        this.owner = owner;
        this.maxStacks = stacks;
        this.stacks = maxStacks;
    }
    
    /**
     * É notificado sobre um estado
     * 
     * @param state Evento que disparou a mensagem
     * @return zeroStacks, que é True se o efeito já estiver sem acúmulos, e False se não
     */  
    public boolean beNotified(String state){
        boolean zeroStacks = owner.effectUsed(this);
        return zeroStacks;
    }


    /**
     * Adiciona acúmulos de um efeito
     * @param num Quantidade de acúmulos a ser adicionada
     */  
    public void addStacks(int num){
        stacks += num;
        if (stacks > maxStacks) stacks = maxStacks;
    }

    /**
     * Obtém o nome do efeito e a quantidade de acúmulos (Getter)
     * @return Nome do efeito, junto à quantidade de acúmulos
     */  
    public String getString() {
        String model = "%s, %d";
        return String.format(model, name, stacks);
    }
    
    /**
     * Obtém o número de acúmulos do efeito (Getter)
     * @return Número de acúmulos do efeito
     */   
    public int getStacks(){
        return stacks;
    }

    /**
     * Obtém o nome do efeito (Getter)
     * @return Nome do efeito
     */   
    public String getName(){
        return name;
    }
}
