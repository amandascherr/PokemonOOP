import cards.DamageCard;
import cards.ParalyzeCard;
import cards.PoisonCard;
import cards.ShieldCard;
import entities.Enemy;
import entities.Hero;
import handlers.BattleBuilder;
import handlers.GameHandler;
import handlers.UIHandler;
import java.util.ArrayList;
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

  private static void isSomeoneDead(ArrayList<Enemy> enemiesList) {
    ArrayList<Enemy> dead = new ArrayList<Enemy>();
    for (int i = 0; i < enemiesList.size(); i++) {
        if (enemiesList.get(i).alive == false) {
            Printer.typingEffect("======= " + enemiesList.get(i).getName() + " desmaiou! =======\n", 30);
            dead.add(enemiesList.get(i));
        }
    }
  
    enemiesList.removeAll(dead);
  }
  
  // Verifica se todo inimigo já está morto
  private static boolean isEveryEnemyDead(ArrayList<Enemy> enemiesList) {
    for (int i = 0; i < enemiesList.size(); i++) {
        if (enemiesList.get(i).alive == true) {
            return false;
        } else {
            enemiesList.remove(i);
        }
    }
    return true;
  }
  

  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    BattleBuilder battleBuilder = new BattleBuilder();
    GameHandler gameHandler = new GameHandler();
    ArrayList<Enemy> enemiesList = new ArrayList<Enemy>();
    int input;
    
    Publisher publisher = new Publisher();
    
    // Instancia as cartas
    DamageCard thunderbolt = new DamageCard("Choque do Trovão", 3, 10);
    DamageCard electroBall = new DamageCard("Esfera Elétrica", 2, 7);
    DamageCard quickAttack = new DamageCard("Ataque Rápido", 1, 3);
    ShieldCard protect = new ShieldCard("Proteger", 2, 6);
    PoisonCard poison = new PoisonCard("Poison", 2, publisher);
    ParalyzeCard paralyze = new ParalyzeCard("Paralyze", 2, publisher);

    // Instancia as entidades principais
    Hero myPokemon = new Hero("Pikachu", 80, 4);
    Enemy Mewtwo = new Enemy("Mewtwo", 20, 3, "Psíquico");
    enemiesList.add(Mewtwo);
    
    // Adiciona a quantidade adequada de cada carta ao deque
    for (int i = 0; i < 3; i++)
      myPokemon.getCardHandler().addCard(thunderbolt);
      myPokemon.getCardHandler().addCard(electroBall);
      myPokemon.getCardHandler().addCard(paralyze);
    for (int i = 0; i < 1; i++)
      myPokemon.getCardHandler().addCard(quickAttack);
    myPokemon.getCardHandler().addCard(protect);
    myPokemon.getCardHandler().addCard(paralyze);   
    myPokemon.getCardHandler().addCard(poison);

    // Introdução
    UIHandler.playIntro(scanner);
    
    // Seleção de modo de jogo
    System.out.println("---> Como gostaria de jogar?\n 1 - Partida Clássica (1x1)\n 2 - Partida Um Contra Muitos (1x3)");
    input = scanner.nextInt();
    scanner.nextLine();
    if (input == 2) {
      Enemy Groudon = new Enemy("Groudon", 20, 3, "Terremoto");
      Enemy Rayquaza = new Enemy("Rayquaza", 20, 3, "Pulso de Dragão");
      enemiesList.add(Groudon);
      enemiesList.add(Rayquaza);
    } else if (input == 1) {
      // Seleção de estilo de partida
      Printer.clearTerminal();
      System.out.println("---> Gostaria de personalizar a partida?\n 1 - Partida clássica\n 2 - Partida personalizada");
      input = scanner.nextInt();
      scanner.nextLine();
      if (input == 2) {
          battleBuilder.getBattleDetails(myPokemon, Mewtwo, scanner);
        }
    }

    // Anúncio de batalha
    UIHandler.announceBattle(myPokemon, enemiesList);
    
    // Loop de turnos
    int shiftCount = 0;
    while (myPokemon.isAlive() && Mewtwo.isAlive()) {
      shiftCount ++;
      Printer.clearTerminal();
      Printer.typingEffect("\n============ Turno #" + shiftCount + " ============", 30);
      
      // Turno do jogador
      Printer.typingEffect("\n========= Vez de " + myPokemon.getName() + " =========\n", 30);
      myPokemon.resetShift();
      gameHandler.getNextHand(shiftCount, myPokemon);
      gameHandler.playerShift(myPokemon, enemiesList);
      // Fim do turno do jogador
      publisher.sendNotification("EndPlayer");

      isSomeoneDead(enemiesList);

      if (isEveryEnemyDead(enemiesList)) {
                UIHandler.victory(myPokemon, enemiesList);
            }
      
      // Turno dos inimigos
      for (int i = 0; i < enemiesList.size(); i++) {
        Printer.typingEffect("\n======= Vez de " + enemiesList.get(i).getName() + " =======\n", 30);
        enemiesList.get(i).resetShift();
        gameHandler.enemyShift(myPokemon, enemiesList.get(i), publisher);
      }

      publisher.sendNotification("EndEnemy");
      if (!myPokemon.isAlive()) {
        UIHandler.defeat(myPokemon, Mewtwo);
      }
    }

    scanner.close();
  }
}

