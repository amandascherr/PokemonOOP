// package src;

import java.util.Scanner;

public class ShiftHandler {

    // Gerencia o turno do pokemon
    public char myShift(Hero myPokemon, Enemy enemy, Scanner scanner, char input) {

        System.out.println("\n---> O que deseja fazer?\n 1 - Usar carta de dano [" + myPokemon.damageCard.getCost() + " energias]");
        System.out.println(" 2 - Usar carta de escudo [" + myPokemon.shieldCard.getCost() + " energias]\n 3 - Encerrar turno");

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
      
      if (enemy.getEnergy() >= 5) {
        enemy.attack(myPokemon);
      } else if (enemy.getEnergy() == 4) {
        enemy.addShield();
      } else {
        System.out.println("---> " + enemy.getName() + " não tem mais energia!");
      }
      
    }
}