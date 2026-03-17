// package src;

import java.util.Scanner;

public class ShiftHandler {

    // Gerencia o turno do pokemon
    public char myShift(Hero myPokemon, Enemy enemy, Scanner scanner) {

        Printer.typingEffect("\n---> O que deseja fazer?\n", 20);
        System.out.println("[0] - Encerrar Turno");

        myPokemon.printCurCards();

        char input = scanner.nextLine().charAt(0);
        Printer.clearTerminal();
        int choice = input - '0';
        if (choice != 0)
          myPokemon.useCard(choice - 1, enemy);
          
        return input;
    }

    // Gerencia a compra de cartas no início de um turno
    public void buyCards(Hero myPokemon, Scanner scanner){
      int input;
      int cardsLeft = 4;

      while (!myPokemon.isCurFull()){
        myPokemon.printBuyList(cardsLeft);
        input = scanner.nextInt();
        scanner.nextLine();
        myPokemon.buyCurCard(input - 1);
        cardsLeft--;
      }
    }

    // Gerencia o turno do inimigo
    public void enemyShift(Hero myPokemon, Enemy enemy) {
      
      if (enemy.getEnergy() >= 5) {
        enemy.attack(myPokemon);
      } else if (enemy.getEnergy() == 4) {
        enemy.addShield(3, 4);
      } else {
        System.out.println("---> " + enemy.getName() + " não tem mais energia!");
      }
      
    }
}