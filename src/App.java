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
    BattleBuilder battleBuilder = new BattleBuilder();
    ShiftHandler shiftHandler = new ShiftHandler();
    Hero myPokemon = new Hero();
    Enemy enemy = new Enemy();
    int input;

    // Introdução e configuração do jogo
    Printer.clearTerminal();
    SoundEffect.playSound("sounds/opening_theme.wav");
    Printer.typingEffect("======= PRESS ENTER TO PLAY =======\n", 30);
    scanner.nextLine();
    Printer.clearTerminal();
    Printer.printAscii();
    Printer.typingEffect("======= Bem-vindo ao POKÉMON Showdown =======\n", 30);
    System.out.println("---> Como gostaria de jogar?\n 1 - Partida clássica\n 2 - Partida personalizada");
    input = scanner.nextInt();
    if (input == 1) {
      battleBuilder.setStandardDetails(myPokemon, enemy);
    } else if (input == 2) {
      battleBuilder.getBattleDetails(myPokemon, enemy, scanner);
    }
    
    Printer.clearTerminal();
    SoundEffect.stopSound();
    SoundEffect.playSound("sounds/battle_trainer.wav");
    System.out.println("\n======= Batalha encontrada! =======");
    Printer.typingEffect("======= " + myPokemon.getName() + " vs " + enemy.getName() + " =======\n", 50);

    // Loop de turnos
    int shiftCount = 0;

    while (myPokemon.isAlive() && enemy.isAlive()) {
      shiftCount ++;
      Printer.clearTerminal();
      Printer.typingEffect("\n======= Turno #" + shiftCount + " =======", 30);
      
      // Turno do jogador
      Printer.typingEffect("\n======= Vez de " + myPokemon.getName() + " =======\n", 30);
      myPokemon.resetShift();
      shiftHandler.buyCards(myPokemon, scanner);
      Printer.clearTerminal();
      while (myPokemon.getEnergy() > 0){
        Printer.typingEffect("\n====== Status ======", 30);
        myPokemon.showStatus();
        enemy.showStatus();
        
        input = shiftHandler.myShift(myPokemon, enemy, scanner);
        if (!enemy.isAlive()) {
          System.out.println("======= " + enemy.getName() + " desmaiou! " + myPokemon.getName() + " venceu a batalha! =======");
          SoundEffect.stopSound();
          SoundEffect.playSound("sounds/victory_trainer.wav");
          Printer.typingEffect("======= VITÓRIA =======\n", 30);
          try {
            Thread.sleep(3000);
          } catch (InterruptedException e) {
            e.printStackTrace();
          }
          System.exit(0);
        }
        if (input == '0') {
          break;
        }
      }
      
      // Turno do inimigo
      Printer.typingEffect("\n======= Vez de " + enemy.getName() + " =======\n", 30);
      enemy.resetShift();
      while (enemy.getEnergy() >= 4) {
        shiftHandler.enemyShift(myPokemon, enemy);
        if (!myPokemon.isAlive()) {
          System.out.println("======= " + myPokemon.getName() + " desmaiou! " + enemy.getName() + " venceu a batalha! =======");
          Printer.typingEffect("======= DERROTA =======\n", 30);
          System.exit(0);
        }
      }
    }

    scanner.close();
  }
}
