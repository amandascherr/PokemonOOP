package map;
import java.util.Scanner;

import entities.Hero;
import handlers.UIHandler;
import observer.Publisher;
import tools.Printer;

/**
 * Classe para controlar o estado do jogo enquanto no mapa.
 * 
 * @version 4.0
 */
public class GameManager {

  GameMap map;
  Hero myPokemon;
  Publisher publisher;
  Scanner scanner;
  UIHandler uiHandler;

  /**
   * Construtor da Classe GameManager
   * 
   * @param myPokemon Pokémon do jogador
   * @param publisher Responsável por publicar eventos
   * @param map Mapa do jogo
   */
  public GameManager(Hero myPokemon, Publisher publisher, GameMap map){
    this.map = map;
    this.myPokemon = myPokemon;
    this.publisher = publisher;
    this.scanner = new Scanner(System.in);
    this.uiHandler = new UIHandler();
  }
  
  /**
   * Roda o jogo indeterminadamente. Caso o jogador perca uma batalha ou acabe todos os níveis, o sistema será encerrado.
   */
  public void Run(){
    while (true) {
      map.getCurrentNode().start();
      Printer.clearTerminal();
      if(!myPokemon.alive){
        uiHandler.defeat(myPokemon);
      }
      Printer.typingEffect("Seu Ouro: " + myPokemon.getGold() + "\n", 30);
      map.printNextNodes();
      int target = scanner.nextInt();
      scanner.nextLine();
      map.moveNode(target);
      uiHandler.wantToSave(scanner, myPokemon, map);
    }
  }
}
