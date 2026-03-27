package effects;

import entities.Entity;

public class Poison extends Effect {

    int poisonDamage;

    public Poison(String name, String description, Entity owner, int stacks, int poisonDamage) {
        super(name, description, owner, stacks);

        this.poisonDamage = poisonDamage;

    }

    

    public void beNotified(){
        System.out.println("----------");
        System.out.println(getString());
        System.out.println(description);
        System.out.println("----------");
        owner.takeDamage(poisonDamage);
        owner.effectUsed(this);
    }

}
