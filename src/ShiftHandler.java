package src;
import java.util.Scanner;

public class ShiftHandler {

    // Gerencia o turno do pokemon
    public void myShift(Hero myPokemon, Enemy enemy, Scanner scanner, char input) {

        System.out.println("\n---> O que deseja fazer?\n 1 - Usar carta de dano [" + myPokemon.damageCard.cost + " energias]");
        System.out.println(" 2 - Usar carta de escudo [" + myPokemon.shieldCard.cost + " energias]\n 3 - Encerrar turno");

        input = scanner.nextLine().charAt(0);
        if (input == '1') {
          myPokemon.damageCard.use(myPokemon, enemy);
        } else if (input == '2') {
          myPokemon.shieldCard.use();
        }
    }

    // Gerencia o turno do inimigo
    public void enemyShift(Hero myPokemon, Enemy enemy) {
      int choice = enemy.random.nextInt(3);
      
      if (choice == 1) {
        if (enemy.energy >= 5) {
          enemy.attack(myPokemon);
        } else if (enemy.energy == 4) {
          enemy.getShield();
        } else {
          System.out.println("---> " + enemy.name + " não tem mais energia!");
        }
      } else if (choice == 2) {
        enemy.attack(myPokemon);
      }
    }

    // Loga os status dos combatentes
    public void showStatus(Hero myPokemon, Enemy enemy) {
      System.out.println("\n---> Vida de " + enemy.name + " : " + enemy.life);
      System.out.println("---> Energia de " + enemy.name + " : " + enemy.energy);
      System.out.println("\n---> Vida de " + myPokemon.name + " : " + myPokemon.life);
      System.out.println("---> Energia de " + myPokemon.name + " : " + myPokemon.energy);
    }
}