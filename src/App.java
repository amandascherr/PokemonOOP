import cards.DamageCard;
import cards.PoisonCard;
import cards.ShieldCard;
import entities.Enemy;
import entities.Hero;
import java.util.Scanner;
import observer.Publisher;
import tools.Printer;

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
    Hero myPokemon = new Hero("Pikachu", 50, 3);
    Enemy enemy = new Enemy("Mewtwo", 50, 3);
    int input;

    Publisher publisher = new Publisher();

    DamageCard thunderbolt = new DamageCard("Choque do Trovão", 3, 10);
    DamageCard electroBall = new DamageCard("Esfera Elétrica", 2, 7);
    DamageCard quickAttack = new DamageCard("Ataque Rápido", 1, 3);
    ShieldCard protect = new ShieldCard("Proteger", 2, 6);

    PoisonCard poison = new PoisonCard("Poison", 1, publisher);

    // Introdução
    UIHandler.playIntro(scanner);

    // Seleção de modo de jogo
    System.out.println("---> Como gostaria de jogar?\n 1 - Partida clássica\n 2 - Partida personalizada");
    input = scanner.nextInt();
    scanner.nextLine();
   if (input == 2) {
      battleBuilder.getBattleDetails(myPokemon, enemy, scanner);

    }

    for (int i = 0; i < 3; i++)
      myPokemon.getCardHandler().addCard(thunderbolt);
    for (int i = 0; i < 2; i++)
      myPokemon.getCardHandler().addCard(electroBall);
    for (int i = 0; i < 1; i++)
      myPokemon.getCardHandler().addCard(quickAttack);

    myPokemon.getCardHandler().addCard(protect);
    myPokemon.getCardHandler().addCard(poison);   
     myPokemon.getCardHandler().addCard(poison);



    

    // Anúncio de batalha
    UIHandler.announceBattle(myPokemon, enemy);

    // Loop de turnos
    int shiftCount = 0;
    while (myPokemon.isAlive() && enemy.isAlive()) {
      shiftCount ++;
      Printer.clearTerminal();
      Printer.typingEffect("\n=========== Turno #" + shiftCount + " ===========", 30);
      
      // Turno do jogador
      Printer.typingEffect("\n========= Vez de " + myPokemon.getName() + " =========\n", 30);
      myPokemon.resetShift();

      // Se este for o primeiro turno, o jogador recebe cartas aleatórias; Se não, compra cartas
      if (shiftCount != 1) {
        shiftHandler.buyCards(myPokemon, scanner);
        Printer.clearTerminal();
      } else {
        myPokemon.getCardHandler().shuffleDeck();
      }

      
      // Enquanto o jogador ainda tem energia, ele joga cartas
      int enemyMove = enemy.decision();
      while (myPokemon.getEnergy() > 0){
        input = shiftHandler.myShift(myPokemon, enemy, scanner);
        if (!enemy.isAlive()) {
          UIHandler.victory(myPokemon, enemy);
        }
        if (input == '0') {
          break;
        }
      }

      // Fim do turno do jogador
      publisher.sendNotification();
      
      
      // Turno do inimigo
      Printer.typingEffect("\n======= Vez de " + enemy.getName() + " =======\n", 30);
      enemy.resetShift();
      shiftHandler.enemyShift(myPokemon, enemy, enemyMove);

      publisher.sendNotification();
      if (!myPokemon.isAlive()) {
        UIHandler.defeat(myPokemon, enemy);
      }
    }
    scanner.close();
  }
}
