// package src;
import java.util.Scanner;

/* 
=== TODO LIST ===
TODO: Melhorar alternativa ao comando não reconhecido
TODO: Deixar tudo da mesma largura no terminal
TODO: Lucky Card
TODO: Quando puder usar herança, unificar o método de getDetails e criar um método isThisCorrect
TODO: Quando puder usar herança, fazer o use das cartas com target e user
ADD: Speed feature
ADD: Batalha em dupla
ADD: Modo versus dois jogadores
 */

public class App {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    Printer printer = new Printer();
    BattleBuilder battleBuilder = new BattleBuilder();
    ShiftHandler shiftHandler = new ShiftHandler();
    Hero myPokemon = new Hero();
    Enemy enemy = new Enemy();
    int input;

    // Introdução e configuração do jogo
    printer.typingEffect("======= PRESS ENTER TO PLAY =======\n");
    scanner.nextLine();
    printer.typingEffect("======= Bem-vindo ao POKÉMON Showdown =======\n");
    System.out.println("---> Como gostaria de jogar?\n 1 - Partida clássica\n 2 - Partida personalizada");
    input = scanner.nextInt();
    if (input == 1) {
      battleBuilder.setStandardDetails(myPokemon, enemy);
    } else if (input == 2) {
      battleBuilder.getBattleDetails(myPokemon, enemy, scanner);
    }
    
    System.out.println("\n======= Batalha encontrada! =======");
    printer.typingEffect("======= " + myPokemon.getName() + " vs " + enemy.getName() + " =======\n");

    // Loop de turnos
    int shiftCount = 0;
    myPokemon.printDeck();
    input = scanner.nextInt();
    myPokemon.buyCurCard(input - 1);
    input = scanner.nextInt();
    myPokemon.buyCurCard(input - 1);


    while (myPokemon.isAlive() && enemy.isAlive()) {
      shiftCount ++;
      printer.typingEffect("\n======= Turno #" + shiftCount + " =======\n");
      
      // Turno do jogador
      printer.typingEffect("\n======= Vez de " + myPokemon.getName() + " =======\n");
      myPokemon.resetShift();
      while (myPokemon.getEnergy() > 0){
        myPokemon.showStatus();
        enemy.showStatus();
        
        input = shiftHandler.myShift(myPokemon, enemy, scanner);
        if (!enemy.isAlive()) {
          System.out.println("======= " + enemy.getName() + " desmaiou! " + myPokemon.getName() + " venceu a batalha! =======");
          printer.typingEffect("======= VITÓRIA =======\n");
          System.exit(0);
        }
        if (input == '0') {
          break;
        }
      }
      
      // Turno do inimigo
      printer.typingEffect("\n======= Vez de " + enemy.getName() + " =======\n");
      enemy.resetShift();
      while (enemy.getEnergy() >= 4) {
        shiftHandler.enemyShift(myPokemon, enemy);
        if (!myPokemon.isAlive()) {
          System.out.println("======= " + myPokemon.getName() + " desmaiou! " + enemy.getName() + " venceu a batalha! =======");
          printer.typingEffect("======= DERROTA =======\n");
          System.exit(0);
        }
      }
    }

    scanner.close();
  }
}
