package src;

public class ShieldCard {

    public String name;
    public int cost;
    public int shieldBonus;

    public void use(Hero myPokemon) {
        if (myPokemon.energy >= cost) {
            myPokemon.getShield();
            System.out.println("\n---> " + myPokemon.name + " ativou " + name + " e ganhou " + shieldBonus + " pontos de escudo!");
        } else {
            System.out.println("\n---> Não há energia o suficiente para utilizar o escudo! Perdeu a vez");
        }
    }
}
