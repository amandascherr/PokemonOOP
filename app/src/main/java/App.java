import java.util.ArrayList;
import java.util.Scanner;

import cards.ConfusionCard;
import cards.DamageCard;
import cards.ParalyzeCard;
import cards.PoisonCard;
import cards.ShieldCard;
import entities.Enemy;
import entities.Hero;
import handlers.GameHandler;
import handlers.UIHandler;
import observer.Publisher;

/**
 * Classe principal para a execução do projeto
 * 
 * @version 4.0
 */
public class App {

  /**
   * Construtor padrão da classe App
   */
  public App() {
  }

    /**
   * Executa o projeto
   *
   * @param args Argumentos da execução
   */
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    GameHandler gameHandler = new GameHandler();
    UIHandler uiHandler = new UIHandler();
    ArrayList<Enemy> enemiesList = new ArrayList<>();
    int input;
    String red = "\u001B[31m";  
    String blue = "\u001B[34m";
    
    Publisher publisher = new Publisher();

    // Instancia as cartas
    DamageCard thunderbolt = new DamageCard("Choque do Trovão", 4, 12);
    DamageCard thunder = new DamageCard("Trovoada", 3, 10);
    DamageCard electroBall = new DamageCard("Esfera Elétrica", 2, 7);
    DamageCard tackle = new DamageCard("Investida", 2, 5);
    DamageCard quickAttack = new DamageCard("Ataque Rápido", 1, 3);
    ShieldCard lightningRod = new ShieldCard("Para-raio", 3, 10);
    ShieldCard protect = new ShieldCard("Proteger", 2, 6);
    ShieldCard lastTry = new ShieldCard("Última chance", 1, 3);
    PoisonCard poison = new PoisonCard("Picada Venenosa", 2, publisher);
    ParalyzeCard paralyze = new ParalyzeCard("Raio Paralisante", 2, publisher);
    ConfusionCard confusion = new ConfusionCard("Raio Confuso", 2, publisher);

    // Instancia as entidades principais
    Hero myPokemon = new Hero("Pikachu", 80, 4, blue);
    Enemy Charmander = new Enemy("Charmander", 20, 3, "Lança-Chamas", red);
    enemiesList.add(Charmander);
    
    // Adiciona a quantidade adequada de cada carta ao deque
    myPokemon.getCardHandler().addCard(thunderbolt);
    myPokemon.getCardHandler().addCard(thunder);
    myPokemon.getCardHandler().addCard(electroBall);
    myPokemon.getCardHandler().addCard(tackle);
    myPokemon.getCardHandler().addCard(quickAttack);
    myPokemon.getCardHandler().addCard(lightningRod);
    myPokemon.getCardHandler().addCard(protect);
    myPokemon.getCardHandler().addCard(lastTry);
    myPokemon.getCardHandler().addCard(paralyze);   
    myPokemon.getCardHandler().addCard(poison);
    myPokemon.getCardHandler().addCard(confusion);


    // Introdução
    uiHandler.playIntro(scanner);

    uiHandler.wantToLoad(scanner, myPokemon);
        
    // Seleção de modo de jogo
    System.out.println("---> Como gostaria de jogar?\n 1. Partida Clássica (1x1)\n 2. Partida Um Contra Muitos (1x3)");
    input = scanner.nextInt();
    scanner.nextLine();
    if (input == 2) {
      Enemy Bulbasaur = new Enemy("Bulbasaur", 20, 3, "Vinhas", red);
      Enemy Squirtle = new Enemy("Squirtle", 20, 3, "Jato d'água", red);
      enemiesList.add(Bulbasaur);
      enemiesList.add(Squirtle);
    }

    // uiHandler.wantToSave(scanner, myPokemon);

    // Anúncio de batalha
    uiHandler.announceBattle(myPokemon, enemiesList);
    
    // Loop de turnos
    gameHandler.battleFight(myPokemon, enemiesList, publisher);

    scanner.close();
  }
}

