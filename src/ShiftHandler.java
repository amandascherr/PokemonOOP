// package src;

import java.util.Scanner;

public class ShiftHandler {

    // Gerencia o turno do pokemon
    public char myShift(Hero myPokemon, Enemy enemy, Scanner scanner) {

        System.out.println("\n---> O que deseja fazer?");
        System.out.println("[" + 0 + "] - Encerrar Turno");

        myPokemon.printCurCards();

        char input = scanner.nextLine().charAt(0);
        int choice = input - '0';
        if (choice != 0)
          myPokemon.useCard(choice - 1, enemy);
          
       
        return input;
    }

    public void buyCards(Hero myPokemon, Scanner scanner){

      int input;
      while (!myPokemon.isCurFull()){
        myPokemon.printDeck();
        input = scanner.nextInt();
        scanner.nextLine();
        myPokemon.buyCurCard(input - 1);
      }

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