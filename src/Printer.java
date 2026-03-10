package src;

public class Printer {

    // Fornece um efeito de digitação à string selecionada
    public void typingEffect(String string) {
        try {
            for (int i = 0; i < string.length(); i++) {
                System.out.print(string.charAt(i));
                Thread.sleep(30);
            }
        } catch (Exception e) {
        }
    }

    // Loga os status dos combatentes
    public void showStatus(Hero myPokemon, Enemy enemy) {
      System.out.print("\n---> Vida de " + enemy.name + " : " + enemy.getLife());
      if (enemy.getShield() != 0) {
        System.out.print(" + " + enemy.getShield() + " de escudo!");
      }
      System.out.println();
      System.out.println("---> Energia de " + enemy.name + " : " + enemy.getEnergy());
      System.out.print("\n---> Vida de " + myPokemon.name + " : " + myPokemon.getLife());
      if (myPokemon.getShield() != 0) {
        System.out.print(" + " + myPokemon.getShield() + " de escudo!");
      }
      System.out.println();
      System.out.println("---> Energia de " + myPokemon.name + " : " + myPokemon.getEnergy());
    }
}