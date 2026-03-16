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
    char input = '0';

    // Introdução e configuração do jogo
    printer.typingEffect("======= PRESS ENTER TO PLAY =======\n");
    scanner.nextLine();
    printer.typingEffect("======= Bem-vindo ao POKÉMON Showdown =======\n");
    System.out.println("---> Como gostaria de jogar?\n 1 - Partida clássica\n 2 - Partida personalizada");
    input = scanner.nextLine().charAt(0);
    if (input == '1') {
      battleBuilder.setStandardDetails(myPokemon, enemy);
    } else if (input == '2') {
      battleBuilder.getBattleDetails(myPokemon, enemy, scanner, input);
    }
    
    System.out.println("\n======= Batalha encontrada! =======");
    printer.typingEffect("======= " + myPokemon.getName() + " vs " + enemy.getName() + " =======\n");

    // Loop de turnos
    int shiftCount = 0;
    myPokemon.printDeck();
    String inputs;
    inputs = scanner.nextLine();
    myPokemon.buyCurCard(Integer.parseInt(inputs) - 1);
    inputs = scanner.nextLine();
    myPokemon.buyCurCard(Integer.parseInt(inputs) - 1);


    while (myPokemon.isAlive(enemy) && enemy.isAlive(myPokemon)) {
      shiftCount ++;
      printer.typingEffect("\n======= Turno #" + shiftCount + " =======\n");
      
      // Turno do jogador
      printer.typingEffect("\n======= Vez de " + myPokemon.getName() + " =======\n");
      myPokemon.resetShift();
      while (myPokemon.getEnergy() > 0){
        printer.showStatus(myPokemon, enemy);
        
        input = shiftHandler.myShift(myPokemon, enemy, scanner, input);
        if (!enemy.isAlive(myPokemon)) {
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
        if (!myPokemon.isAlive(enemy)) {
          System.out.println("======= " + myPokemon.getName() + " desmaiou! " + enemy.getName() + " venceu a batalha! =======");
          printer.typingEffect("======= DERROTA =======\n");
          System.exit(0);
        }
      }
    }

    scanner.close();
  }
}
