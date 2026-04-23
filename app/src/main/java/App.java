import java.util.Scanner;

import cards.Card;
import cards.ConfusionCard;
import cards.DamageCard;
import cards.ParalyzeCard;
import cards.PoisonCard;
import cards.ShieldCard;
import entities.Hero;
import handlers.CardHandler;
import handlers.UIHandler;
import map.GameManager;
import map.GameMap;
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
    UIHandler uiHandler = new UIHandler();
    String blue = "\u001B[34m";
    
    Publisher publisher = new Publisher();

    // Instancia as cartas
    DamageCard thunderbolt = new DamageCard("Choque do Trovão", 4, 1, 12);
    DamageCard thunder = new DamageCard("Trovoada", 3, 2, 10);
    DamageCard electroBall = new DamageCard("Esfera Elétrica", 2, 3, 7);
    DamageCard tackle = new DamageCard("Investida", 2, 4, 5);
    DamageCard quickAttack = new DamageCard("Ataque Rápido", 1, 5, 3);
    ShieldCard lightningRod = new ShieldCard("Para-raio", 3, 6, 10);
    ShieldCard protect = new ShieldCard("Proteger", 2, 7, 6);
    ShieldCard lastTry = new ShieldCard("Última chance", 1, 8, 3);
    PoisonCard poison = new PoisonCard("Picada Venenosa", 2, 9, publisher);
    ParalyzeCard paralyze = new ParalyzeCard("Raio Paralisante", 2, 10, publisher);
    ConfusionCard confusion = new ConfusionCard("Raio Confuso", 2, 11, publisher);

    // Instancia as entidades principais
    Hero myPokemon = new Hero("Pikachu", 80, 4, blue);
    GameMap map = new GameMap(myPokemon);

    // Adiciona a quantidade adequada de cada carta ao deque
    CardHandler.everyCard.add(thunderbolt);
    CardHandler.everyCard.add(thunder);
    CardHandler.everyCard.add(electroBall);
    CardHandler.everyCard.add(tackle);
    CardHandler.everyCard.add(quickAttack);
    CardHandler.everyCard.add(lightningRod);
    CardHandler.everyCard.add(protect);
    CardHandler.everyCard.add(lastTry);
    CardHandler.everyCard.add(paralyze);
    CardHandler.everyCard.add(poison);
    CardHandler.everyCard.add(confusion);

    GameManager manager = new GameManager(myPokemon, publisher, map);
    
    // Introdução
    uiHandler.playIntro(scanner);
    
    if (!uiHandler.wantToLoad(scanner, myPokemon, map, CardHandler.everyCard)) {
      for (Card card : CardHandler.everyCard) {
        myPokemon.getCardHandler().addCard(card);
      }
    }

    manager.Run();

    scanner.close();
  }
}

