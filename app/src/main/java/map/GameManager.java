package map;
import java.util.Scanner;

import entities.Hero;
import handlers.Battle;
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

  public GameManager(Hero myPokemon, Publisher publisher){
    this.battleHandler = new Battle();
    this.map = new GameMap();
    this.myPokemon = myPokemon;
    this.publisher = publisher;
  }
  
  public void Run(){
    while (true) {
      battleHandler.battleFight(this.myPokemon, map.getEnemList(), this.publisher);
      map.printNextNodes();
      Scanner scanner = new Scanner(System.in);
      int target = scanner.nextInt();
      scanner.nextLine();
      map.moveNode(target);
    }
  }

 

}
