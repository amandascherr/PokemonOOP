package handlers;
import entities.Enemy;
import entities.Hero;
import java.util.Scanner;
import tools.Printer;

public class ShiftHandler {

    // Gerencia o turno do pokemon
    public char myShift(Hero myPokemon, Enemy enemy, Scanner scanner) {
        Printer.typingEffect("\n======== Status ========", 30);
        myPokemon.showStatus();
        enemy.showStatus();

        Printer.typingEffect("\n---> O que deseja fazer?\n", 20);
        System.out.println("[0] Encerrar Turno");

        myPokemon.getCardHandler().printCurCards();;

        char input = scanner.nextLine().charAt(0);
        Printer.clearTerminal();
        int choice = input - '0';
        if (choice != 0)
          myPokemon.use(choice - 1, enemy);
          
        return input;
    }

    // Gerencia a compra de cartas no início de um turno
    public void buyCards(Hero myPokemon, Scanner scanner){
      int input;
      int cardsLeft = 4;

      while (!myPokemon.getCardHandler().isCurFull()){
        myPokemon.getCardHandler().printBuyList(cardsLeft);
        input = scanner.nextInt();
        scanner.nextLine();
        myPokemon.getCardHandler().buyCurCard(input - 1);
        cardsLeft--;
      }
    }

    // Gerencia o turno do inimigo
    public void enemyShift(Hero myPokemon, Enemy enemy) {
      
      if (enemy.decision == 3) {
        enemy.addShield(6);
        Printer.typingEffect("---> " + enemy.getName() + " usou Proteger e ganhou 6 de escudo!", 30); 
        enemy.attack(myPokemon, "Ataque Rápido", 3);
      } else {
        enemy.attack(myPokemon, enemy.mainAttack, 8);
      }
      System.out.println("---> " + enemy.getName() + " não tem mais energia!"); 

      try {
        Thread.sleep(2000);
      } catch (InterruptedException e) {
          e.printStackTrace();
      }
    }
}