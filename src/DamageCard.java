package src;
public class DamageCard {

    public String name;
    public int cost;

    public DamageCard(){

    }

    // Dá dano ao adversário
    public void use(Hero myPokemon, Enemy enemy) {
        if (myPokemon.energy >= cost) {
            myPokemon.energy -= cost;
            int damage = 5 + myPokemon.random.nextInt(6);
            enemy.takeDamage(damage);
            System.out.println("\n---> " + myPokemon.name + " usou " + name + " e deu " + damage + " de dano!");
            if (damage == 10) {
                System.out.println("---> Dano crítico!");
            }
        } else {
            System.out.println("\n---> Não há energia o suficiente para utilizar este golpe! Perdeu a vez");
        }
    }
}
