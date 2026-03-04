package src;
public class DamageCard {

    public String name;
    public int cost;

    public DamageCard(){

    }

    public void use(Hero myPokemon, Enemy enemy) {
        if (myPokemon.energy >= cost) {
            enemy.takeDamage(myPokemon.random.nextInt(10));
        }
    }
}
