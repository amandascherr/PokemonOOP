package effects;

import entities.Entity;
import tools.Printer;

/**
 * Classe filha de Effect para representar o efeito de veneno
 * 
 * @author Matheus Oliveira
 * @version 1.0
 */
public class Poison extends Effect {

    /** Dano de veneno */
    int poisonDamage;

    /**
     * Construtor do efeito de veneno
     * 
     * @param name Nome do efeito
     * @param description Descrição do efeito
     * @param owner Entidade possuidora do efeito
     * @param stacks Número de acúmulos do efeito
     * @param poisonDamage Dano de veneno
     */   
    public Poison(String name, String description, Entity owner, int stacks, int poisonDamage) {
        super(name, description, owner, stacks);
        this.poisonDamage = poisonDamage;
    }

    /**
     * Permite que a classe reaja a um evento
     * 
     * @param state Evento ocorrido
     * @return Chamada da função super correspondente
     */   
    public boolean beNotified(String state){
        System.out.println("----------");
        Printer.typingEffect(description + " em: " + owner.getName() + "\n", 30);
        System.out.println("----------");

        Printer.sleep(1500);

        owner.takeDamage(poisonDamage);
        return super.beNotified(state);
    }

}
