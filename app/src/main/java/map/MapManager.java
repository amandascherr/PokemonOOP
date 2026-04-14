package map;
import javax.swing.tree.DefaultMutableTreeNode;

import entities.Enemy;
import handlers.GameHandler;

/**
 * Classe para controlar o estado do jogo enquanto no mapa.
 * 
 * @version 4.0
 */
public class MapManager {

  // Transformar em GameManger
  // Criar um GameBuilder -> Rodar a lógica do jogo
  // Navegar entre nós -> o Nó retorna apenas a lista de inimigos.


  DefaultMutableTreeNode root;
  GameHandler gameHandler;
  NodeLevel currentNode;


  public MapManager(){
    gameHandler = new GameHandler();
    initNodes();
    currentNode = (NodeLevel) root.getUserObject();

  }
  
  public void Run(){
    while (true) { 
        break;
    }
  }

  private void initNodes(){
    NodeLevel node1 = new NodeLevel();
    node1.addEnemy(new Enemy("Bulbasaur", 20, 3, "Vinhas", "\u001B[31m"));
    root = new DefaultMutableTreeNode(node1);

  }

}
