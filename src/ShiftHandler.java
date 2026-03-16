// package src;

import java.util.Scanner;

public class ShiftHandler {

    // Gerencia o turno do pokemon
    public char myShift(Hero myPokemon, Enemy enemy, Scanner scanner, char input) {

        System.out.println("\n---> O que deseja fazer?");
        myPokemon.printCurCards();

        input = scanner.nextLine().charAt(0);
        int choice = input - '0';
        myPokemon.useCard(choice - 1, enemy);
       
        return input;
    }

    // Gerencia o turno do inimigo
    public void enemyShift(Hero myPokemon, Enemy enemy) {
      
      if (enemy.getEnergy() >= 5) {
        enemy.attack(myPokemon);
      } else if (enemy.getEnergy() == 4) {
        //valores escolhidos aqui sao 100% abstratos
        enemy.addShield(5, 5);
      } else {
        System.out.println("---> " + enemy.getName() + " não tem mais energia!");
      }
      
    }
}