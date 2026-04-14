package map;
import java.util.Scanner;

import entities.Hero;
import handlers.Battle;
import handlers.UIHandler;
import observer.Publisher;

/**
 * Classe para controlar o estado do jogo enquanto no mapa.
 * 
 * @version 4.0
 */
public class GameManager {

  // Transformar em GameManger
  // Criar um GameBuilder -> Rodar a lógica do jogo
  // Navegar entre nós -> o Nó retorna apenas a lista de inimigos.

  Battle battleHandler;
  GameMap map;
  Hero myPokemon;
  Publisher publisher;
  Scanner scanner;
  UIHandler uiHandler;

  public GameManager(Hero myPokemon, Publisher publisher, GameMap map){
    this.battleHandler = new Battle();
    this.map = map;
    this.myPokemon = myPokemon;
    this.publisher = publisher;
    this.scanner = new Scanner(System.in);
    this.uiHandler = new UIHandler();
  }
  
  public void Run(){
    while (true) {
      battleHandler.battleFight(this.myPokemon, map.getEnemList(), this.publisher, map);
      if (myPokemon.getLife() <= 0) {
        System.exit(0);
      }
      map.printNextNodes();
      int target = scanner.nextInt();
      scanner.nextLine();
      map.moveNode(target);
      uiHandler.wantToSave(scanner, myPokemon, map);
    }
  }
}
