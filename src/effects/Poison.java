package effects;

import entities.Entity;
import observer.Publisher;
import tools.Printer;

public class Poison extends Effect {

    int poisonDamage;

    public Poison(String name, String description, Entity owner, int stacks, int poisonDamage) {
        super(name, description, owner, stacks);

        this.poisonDamage = poisonDamage;

    }

    

    public boolean  beNotified(){
        System.out.println("----------");
        Printer.typingEffect(description + " no: " + owner.getName() + "\n", 30);
        System.out.println("----------");

        Printer.sleep(1500);

        owner.takeDamage(poisonDamage);
        boolean zeroStacks = owner.effectUsed(this);
        return zeroStacks;
    }

}
