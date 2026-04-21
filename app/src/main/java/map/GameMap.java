package map;

import java.util.ArrayList;
import java.util.Collections;

import javax.swing.tree.DefaultMutableTreeNode;

import entities.Enemy;
import tools.Printer;

/**
 * Classe responsável por representar o mapa do jogo
 * 
 * @author Matheus Oliveira
 * @version 1.0
 */   
public class GameMap {
  
  private DefaultMutableTreeNode root;
  private DefaultMutableTreeNode currentNode;
  private ArrayList<Integer> path = new ArrayList<>();
  private String red = "\u001B[31m";  

  /**
   * Construtor da Classe GameMap
   */   
  public GameMap(){
    initNodes();
    this.currentNode = root;
  }

  /**
   * Imprime os nós para os quais é possível seguir
   */   
  public void printNextNodes(){
    if (currentNode.getChildCount() == 0) {
      Printer.typingEffect("Parabéns! Você concluiu todas as fases! \n", 50);
      System.exit(0);
    }
    Printer.typingEffect("Escolha para qual fase você irá: \n", 50);
    for (int i = 0; i < currentNode.getChildCount(); i++){
      DefaultMutableTreeNode node_i = (DefaultMutableTreeNode)currentNode.getChildAt(i);
      NodeLevel obj = (NodeLevel) node_i.getUserObject();
      System.out.printf("[%d] %s\n", i, obj.getName());
    }
  }

  /**
   * Move o herói para um nó adjacente
   * 
   * @param index Índice do nó alvo
   */   
  public void moveNode(int index){
    path.add(index);
    this.currentNode = (DefaultMutableTreeNode)currentNode.getChildAt(index);
  }


  /**
   * Retorna a lista de inimigos do nó
   * 
   * @return node.getEnemies Inimigos do nó alvo
   */   
  public ArrayList<Enemy> getEnemList(){
    NodeLevel node = (NodeLevel) currentNode.getUserObject();
    return node.getEnemies();
  }

  /**
   * Retorna o nó atual
   * 
   * @return currentNode Nó atual
   */   
  public DefaultMutableTreeNode getCurrentNode() {
    return currentNode;
  }

  /**
   * Retorna o caminho percorrido
   * 
   * @return path Lista de identificadores do caminho
   */   
  public ArrayList<Integer> getPath() {
    return path;
  }

  /**
   * Define o caminho percorrido pelo herói
   * 
   * @param path Lista de identificadores do caminho
   */   
  public void setPath(ArrayList<Integer> path) {
    this.path = path;
    this.currentNode = root;
    for (int index : path) {
        this.currentNode = (DefaultMutableTreeNode) currentNode.getChildAt(index);
    }
  }

  /**
   * Devolve a quantidade total de nós na árvore
   * @return Quantidade total de nós.
   */
  public int getTreeSize(){

    // Simpler way:
    int totalNodes = Collections.list(root.depthFirstEnumeration()).size();
    return totalNodes;
  }

  /**
   * Inicializa todos os nós
   */   
  private void initNodes(){
    NodeLevel node1 = new NodeLevel("Jardim Hostil");
    NodeLevel node2 = new NodeLevel("Vulcão Flamejante");
    NodeLevel node3 = new NodeLevel("Bosque Assustador");
    NodeLevel node4 = new NodeLevel("Praia Perigosa");
    NodeLevel node5 = new NodeLevel("Magma Traiçoeiro");
    NodeLevel node6 = new NodeLevel("Lava Impiedosa");
    NodeLevel node7 = new NodeLevel("Floresta Sombria");
    NodeLevel node8 = new NodeLevel("Selva Selvagem");
    NodeLevel node9 = new NodeLevel("Oceano Asqueroso");
    NodeLevel node10 = new NodeLevel("Mar Sinistro");
    NodeLevel node11 = new NodeLevel("[Secreto!] Nível Final");

    //Default tree node:
    DefaultMutableTreeNode nodeTree1 = new DefaultMutableTreeNode(node2);
    DefaultMutableTreeNode nodeTree2 = new DefaultMutableTreeNode(node3);
    DefaultMutableTreeNode nodeTree3 = new DefaultMutableTreeNode(node4);
    DefaultMutableTreeNode nodeTree4 = new DefaultMutableTreeNode(node5);
    DefaultMutableTreeNode nodeTree5 = new DefaultMutableTreeNode(node6);
    DefaultMutableTreeNode nodeTree6 = new DefaultMutableTreeNode(node7);
    DefaultMutableTreeNode nodeTree7 = new DefaultMutableTreeNode(node8);
    DefaultMutableTreeNode nodeTree8 = new DefaultMutableTreeNode(node9);
    DefaultMutableTreeNode nodeTree9 = new DefaultMutableTreeNode(node10);
    DefaultMutableTreeNode nodeTree10 = new DefaultMutableTreeNode(node11);

    // node1
    node1.addEnemy(new Enemy("Jigglypuff", 10, 3, "Cantar", red));
    // node2
    node2.addEnemy(new Enemy("Charmander", 20, 3, "Lança-Chamas", red));
    // node3
    node3.addEnemy(new Enemy("Bulbasaur", 20, 3, "Vinhas", red));
    // node4
    node4.addEnemy(new Enemy("Squirtle", 20, 3, "Jato d'água", red));
    // node5
    node5.addEnemy(new Enemy("Charmander", 20, 3, "Lança-Chamas", red));
    node5.addEnemy(new Enemy("Snorlax", 30, 3, "Ronco", red));
    // node6
    node6.addEnemy(new Enemy("Charizard", 40, 3, "Explosão", red));
    // node7
    node7.addEnemy(new Enemy("Bulbasaur", 20, 3, "Vinhas", red));
    node7.addEnemy(new Enemy("Mimikyu", 30, 3, "Sombras", red));
    // node8
    node8.addEnemy(new Enemy("Gengar", 40, 3, "Garra Sombria", red));
    // node9
    node9.addEnemy(new Enemy("Squirtle", 20, 3, "Jato d'água", red));
    node9.addEnemy(new Enemy("Mew", 30, 3, "Psíquico", red));
    // node10
    node10.addEnemy(new Enemy("Blastoise", 40, 3, "Canhão d'água", red));
    // node11
    node11.addEnemy(new Enemy("Charmander", 20, 3, "Lança-Chamas", red));
    node11.addEnemy(new Enemy("Bulbasaur", 20, 3, "Vinhas", red));
    node11.addEnemy(new Enemy("Squirtle", 20, 3, "Jato d'água", red));


    // Caminhos entre nós
    root = new DefaultMutableTreeNode(node1);
    root.add(nodeTree1);
    root.add(nodeTree2);
    root.add(nodeTree3);

    nodeTree1.add(nodeTree4);
    nodeTree1.add(nodeTree5);

    nodeTree2.add(nodeTree6);
    nodeTree2.add(nodeTree7);

    nodeTree3.add(nodeTree8);
    nodeTree3.add(nodeTree9);

    // Nível Secreto
    nodeTree7.add(nodeTree10);
  }
}
