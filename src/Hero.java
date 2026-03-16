// package src;

public class Hero extends Entity {
    
    public DamageCard damageCard;
    public ShieldCard shieldCard;

    public Hero(){
        damageCard = new DamageCard(5);
        shieldCard = new ShieldCard(4, 3);
    }

}
