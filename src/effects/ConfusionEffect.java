package effects;

import entities.Entity;

public class ConfusionEffect extends Effect {
    
     public ConfusionEffect(String name, String description, Entity owner, int stacks) {
        super(name, description, owner, stacks);
    }

    public boolean  beNotified(){
      return false;
    }




}
