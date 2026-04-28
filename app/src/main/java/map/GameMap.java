package map;

import java.util.ArrayList;
import java.util.Collections;

import javax.swing.tree.DefaultMutableTreeNode;

import entities.Enemy;
import entities.Hero;
import events.Battle;
import events.Campfire;
import events.Store;
import observer.Publisher;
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
  private Hero myPokemon;

  /**
   * Construtor da Classe GameMap
   */   
  public GameMap(Hero myPokemon){
    this.myPokemon = myPokemon;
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
   * Retorna o nó atual
   * 
   * @return currentNode Nó atual
   */   
  public NodeLevel getCurrentNode() {
    return (NodeLevel) currentNode.getUserObject();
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

    ArrayList<Enemy> enemiesList1 = new ArrayList<Enemy>();
    ArrayList<Enemy> enemiesList2 = new ArrayList<Enemy>();
    ArrayList<Enemy> enemiesList3 = new ArrayList<Enemy>();
    ArrayList<Enemy> enemiesList4 = new ArrayList<Enemy>();
    ArrayList<Enemy> enemiesList5 = new ArrayList<Enemy>();
    ArrayList<Enemy> enemiesList6 = new ArrayList<Enemy>();
    ArrayList<Enemy> enemiesList7 = new ArrayList<Enemy>();
    ArrayList<Enemy> enemiesList8 = new ArrayList<Enemy>();
    ArrayList<Enemy> enemiesList9 = new ArrayList<Enemy>();
    ArrayList<Enemy> enemiesList10 = new ArrayList<Enemy>();
    ArrayList<Enemy> enemiesList11 = new ArrayList<Enemy>();

    enemiesList1.add(new Enemy("Jigglypuff", 10, 3, "Cantar", red));
    // node1
    // node2
    enemiesList2.add(new Enemy("Charmander", 20, 3, "Lança-Chamas", red));
    // node3
    enemiesList3.add(new Enemy("Bulbasaur", 20, 3, "Vinhas", red));
    // node4
    enemiesList4.add(new Enemy("Squirtle", 20, 3, "Jato d'água", red));
    // node5
    enemiesList5.add(new Enemy("Charmander", 20, 3, "Lança-Chamas", red));
    enemiesList5.add(new Enemy("Snorlax", 30, 3, "Ronco", red));
    // node6
    enemiesList6.add(new Enemy("Charizard", 40, 3, "Explosão", red));
    // node7
    enemiesList7.add(new Enemy("Bulbasaur", 20, 3, "Vinhas", red));
    enemiesList7.add(new Enemy("Mimikyu", 30, 3, "Sombras", red));
    // node8
    enemiesList8.add(new Enemy("Gengar", 40, 3, "Garra Sombria", red));
    // node9
    enemiesList9.add(new Enemy("Squirtle", 20, 3, "Jato d'água", red));
    enemiesList9.add(new Enemy("Mew", 30, 3, "Psíquico", red));
    // node10
    enemiesList10.add(new Enemy("Blastoise", 40, 3, "Canhão d'água", red));
    // node11
    enemiesList11.add(new Enemy("Charmander", 20, 3, "Lança-Chamas", red));
    enemiesList11.add(new Enemy("Bulbasaur", 20, 3, "Vinhas", red));
    enemiesList11.add(new Enemy("Squirtle", 20, 3, "Jato d'água", red));


    NodeLevel node1 = new NodeLevel("Jardim Hostil", new Store(myPokemon));//new Battle(myPokemon, enemiesList1, this)
    NodeLevel node2 = new NodeLevel("Vulcão Flamejante", new Battle(myPokemon, enemiesList2, this));
    NodeLevel node3 = new NodeLevel("Bosque Assustador", new Battle(myPokemon, enemiesList3, this));
    NodeLevel node4 = new NodeLevel("Praia Perigosa", new Battle(myPokemon, enemiesList4, this));
    NodeLevel node5 = new NodeLevel("Magma Traiçoeiro", new Battle(myPokemon, enemiesList5, this));
    NodeLevel node6 = new NodeLevel("Lava Impiedosa", new Battle(myPokemon, enemiesList6, this));
    NodeLevel node7 = new NodeLevel("Floresta Sombria", new Battle(myPokemon, enemiesList7, this));
    NodeLevel node8 = new NodeLevel("Selva Selvagem", new Battle(myPokemon, enemiesList8, this));
    NodeLevel node9 = new NodeLevel("Oceano Asqueroso", new Battle(myPokemon, enemiesList9, this));
    NodeLevel node10 = new NodeLevel("Mar Sinistro", new Battle(myPokemon, enemiesList10, this));
    NodeLevel node11 = new NodeLevel("[Secreto!] Nível Final", new Battle(myPokemon, enemiesList11, this));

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
