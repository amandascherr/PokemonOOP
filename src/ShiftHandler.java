package src;
import java.util.Scanner;

public class ShiftHandler {

    // Gerencia o turno do pokemon
    public char myShift(Hero myPokemon, Enemy enemy, Scanner scanner, char input) {

        System.out.println("\n---> O que deseja fazer?\n 1 - Usar carta de dano [" + myPokemon.damageCard.cost + " energias]");
        System.out.println(" 2 - Usar carta de escudo [" + myPokemon.shieldCard.cost + " energias]\n 3 - Encerrar turno");

        input = scanner.nextLine().charAt(0);
        if (input == '1') {
          myPokemon.damageCard.use(myPokemon, enemy);
        } else if (input == '2') {
          myPokemon.shieldCard.use(myPokemon);
        }
        return input;
    }

    // Gerencia o turno do inimigo
    public void enemyShift(Hero myPokemon, Enemy enemy) {
      
      if (enemy.energy >= 5) {
        enemy.attack(myPokemon);
      } else if (enemy.energy == 4) {
        enemy.getShield();
      } else {
        System.out.println("---> " + enemy.name + " não tem mais energia!");
      }
      
    }

    // Loga os status dos combatentes
    public void showStatus(Hero myPokemon, Enemy enemy) {
      System.out.print("\n---> Vida de " + enemy.name + " : " + enemy.life);
      if (enemy.shield != 0) {
        System.out.print(" + " + enemy.shield + " de escudo!");
      }
      System.out.println();
      System.out.println("---> Energia de " + enemy.name + " : " + enemy.energy);
      System.out.print("\n---> Vida de " + myPokemon.name + " : " + myPokemon.life);
      if (myPokemon.shield != 0) {
        System.out.print(" + " + myPokemon.shield + " de escudo!");
      }
      System.out.println();
      System.out.println("---> Energia de " + myPokemon.name + " : " + myPokemon.energy);
    }
}