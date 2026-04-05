package effects;

import entities.Enemy;
import entities.Entity;
import entities.Hero;
import tools.Printer;

  public class Paralyze extends Effect {

      public Paralyze(String name, String description, Entity owner, int stacks) {
        super(name, description, owner, stacks);
      
      }

  @Override
  public boolean beNotified(String state){

    
    if((owner instanceof Hero && state.equals("EndEnemy") ) ||  (owner instanceof  Enemy && state.equals("EndPlayer"))){
        System.out.println("----------");
        Printer.typingEffect(owner.getName() + " " + description + "\n", 30);
        System.out.println("----------");
        Printer.sleep(1500);


        owner.setEntityState("Paralyzed");
    }

    if(owner instanceof Hero && state.equals("EndPlayer")){
      boolean zeroStacks = super.beNotified(state);
      if(zeroStacks)
        owner.setEntityState("Normal");
      return zeroStacks;
    } else if (owner instanceof Enemy && state.equals("EndEnemy")){
      boolean zeroStacks = super.beNotified(state);
      if(zeroStacks)
        owner.setEntityState("Normal");
        return zeroStacks;    
    }
      return false;
  }

 

}