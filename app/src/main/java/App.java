import java.util.ArrayList;
import java.util.Scanner;

import cards.DamageCard;
import cards.ParalyzeCard;
import cards.PoisonCard;
import cards.ShieldCard;
import entities.Enemy;
import entities.Hero;
import handlers.GameHandler;
import handlers.UIHandler;
import observer.Publisher;

/* 
=== TODO LIST ===
TODO: Melhorar alternativa ao comando não reconhecido
TODO: Deixar tudo da mesma largura no terminal
TODO: Lucky Card
ADD: Speed feature
 */

public class App {

  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    GameHandler gameHandler = new GameHandler();
    UIHandler uiHandler = new UIHandler();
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
    Enemy Charmander = new Enemy("Charmander", 20, 3, "Lança-Chamas");
    enemiesList.add(Charmander);
    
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
    uiHandler.playIntro(scanner);
    
    // Seleção de modo de jogo
    System.out.println("---> Como gostaria de jogar?\n 1 - Partida Clássica (1x1)\n 2 - Partida Um Contra Muitos (1x3)");
    input = scanner.nextInt();
    scanner.nextLine();
    if (input == 2) {
      Enemy Bulbasaur = new Enemy("Bulbasaur", 20, 3, "Vinhas");
      Enemy Squirtle = new Enemy("Squirtle", 20, 3, "Jato d'água");
      enemiesList.add(Bulbasaur);
      enemiesList.add(Squirtle);
    }
    
    // Anúncio de batalha
    uiHandler.announceBattle(myPokemon, enemiesList);
    
    // Loop de turnos
    gameHandler.battleFight(myPokemon, enemiesList, publisher);

    scanner.close();
  }
}

