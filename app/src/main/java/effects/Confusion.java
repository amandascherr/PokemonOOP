package effects;

import entities.Enemy;
import entities.Entity;
import entities.Hero;
import tools.Printer;

/**
 * Classe filha de Effect para representar o efeito de confusão
 * 
 * @author Matheus Oliveira
 * @version 1.0
 */
public class Confusion extends Effect {

  /**
     * Construtor do efeito de confusão
     * 
     * @param name Nome do efeito
     * @param description Descrição do efeito
     * @param owner Entidade possuidora do efeito
     * @param stacks Número de acúmulos do efeito
     */   
  public Confusion(String name, String description, Entity owner, int stacks) {
    super(name, description, owner, stacks);
  
  }

  @Override
  public boolean beNotified(String state){


  if((owner instanceof Hero && state.equals("EndEnemy") ) ||  (owner instanceof  Enemy && state.equals("EndPlayer"))){
        System.out.println("----------");
        Printer.typingEffect(owner.getName() + " " + description + "\n", 30);
        System.out.println("----------");
        Printer.sleep(1500);


        owner.setEntityState("confused");
    }

    if(owner instanceof Hero && state.equals("EndPlayer")){
      boolean zeroStacks = super.beNotified(state);
      if(zeroStacks)
        owner.setEntityState("normal");
      return zeroStacks;
    } else if (owner instanceof Enemy && state.equals("EndEnemy")){
      boolean zeroStacks = super.beNotified(state);
      if(zeroStacks)
        owner.setEntityState("normal");
        return zeroStacks;    
    }
      return false;
  }
}
