package map;

import java.util.ArrayList;
import java.util.Collections;

import javax.swing.DefaultBoundedRangeModel;
import javax.swing.tree.DefaultMutableTreeNode;

import entities.Enemy;
import entities.Hero;
import events.Battle;
import events.Campfire;
import events.Choice;
import events.Store;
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
   * 
   * @param myPokemon Pokémon do jogador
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

    // Listas de inimigos disponíveis 
    ArrayList<Enemy> enemiesList1 = new ArrayList<Enemy>();
    enemiesList1.add(new Enemy("Jigglypuff", 10, 3, "Cantar", red));

    ArrayList<Enemy> enemiesList2 = new ArrayList<Enemy>();
    enemiesList2.add(new Enemy("Charmander", 20, 3, "Lança-Chamas", red));

    ArrayList<Enemy> enemiesList3 = new ArrayList<Enemy>();
    enemiesList3.add(new Enemy("Bulbasaur", 20, 3, "Vinhas", red));

    ArrayList<Enemy> enemiesList4 = new ArrayList<Enemy>();
    enemiesList4.add(new Enemy("Squirtle", 20, 3, "Jato d'água", red));

    ArrayList<Enemy> enemiesList5 = new ArrayList<Enemy>();
    enemiesList5.add(new Enemy("Charmander", 20, 3, "Lança-Chamas", red));
    enemiesList5.add(new Enemy("Snorlax", 30, 3, "Ronco", red));

    ArrayList<Enemy> enemiesList6 = new ArrayList<Enemy>();
    enemiesList6.add(new Enemy("Charizard", 40, 3, "Explosão", red));

    ArrayList<Enemy> enemiesList7 = new ArrayList<Enemy>();
    enemiesList7.add(new Enemy("Bulbasaur", 20, 3, "Vinhas", red));
    enemiesList7.add(new Enemy("Mimikyu", 30, 3, "Sombras", red));

    ArrayList<Enemy> enemiesList8 = new ArrayList<Enemy>();
    enemiesList8.add(new Enemy("Gengar", 40, 3, "Garra Sombria", red));

    ArrayList<Enemy> enemiesList9 = new ArrayList<Enemy>();
    enemiesList9.add(new Enemy("Squirtle", 20, 3, "Jato d'água", red));
    enemiesList9.add(new Enemy("Mew", 30, 3, "Psíquico", red));
    
    ArrayList<Enemy> enemiesList10 = new ArrayList<Enemy>();
    enemiesList10.add(new Enemy("Blastoise", 40, 3, "Canhão d'água", red));
    
    ArrayList<Enemy> enemiesList11 = new ArrayList<Enemy>();
    enemiesList11.add(new Enemy("Charmander", 20, 3, "Lança-Chamas", red));
    enemiesList11.add(new Enemy("Bulbasaur", 20, 3, "Vinhas", red));
    enemiesList11.add(new Enemy("Squirtle", 20, 3, "Jato d'água", red));

    // Batalhas
    NodeLevel battle1 = new NodeLevel("Jardim Hostil", new Battle(myPokemon, enemiesList1, this));

    NodeLevel battle2 = new NodeLevel("Vulcão Flamejante", new Battle(myPokemon, enemiesList2, this));
    NodeLevel battle3 = new NodeLevel("Bosque Assustador", new Battle(myPokemon, enemiesList3, this));
    NodeLevel battle4 = new NodeLevel("Praia Perigosa", new Battle(myPokemon, enemiesList4, this));

    NodeLevel battle5 = new NodeLevel("Magma Traiçoeiro", new Battle(myPokemon, enemiesList5, this));
    NodeLevel battle6 = new NodeLevel("Lava Impiedosa", new Battle(myPokemon, enemiesList6, this));
    NodeLevel battle7 = new NodeLevel("Floresta Sombria", new Battle(myPokemon, enemiesList7, this));
    NodeLevel battle8 = new NodeLevel("Selva Selvagem", new Battle(myPokemon, enemiesList8, this));
    NodeLevel battle9 = new NodeLevel("Oceano Asqueroso", new Battle(myPokemon, enemiesList9, this));
    NodeLevel battle10 = new NodeLevel("Mar Sinistro", new Battle(myPokemon, enemiesList10, this));
    NodeLevel battle11 = new NodeLevel("[Secreto!] Nível Final", new Battle(myPokemon, enemiesList11, this));

    // Lojas
    NodeLevel store1 = new NodeLevel("Loja Flamejante", new Store(myPokemon));
    NodeLevel store2 = new NodeLevel("Loja da Selva", new Store(myPokemon));
    NodeLevel store3 = new NodeLevel("Loja Submersa", new Store(myPokemon));

    // Fogueiras
    NodeLevel fire1 = new NodeLevel("Fogueira Fogueira", new Campfire(myPokemon));
    NodeLevel fire2 = new NodeLevel("Descanso da Selva", new Campfire(myPokemon));
    NodeLevel fire3 = new NodeLevel("Fogueira Molhada", new Campfire(myPokemon));

    // Escolhas
    NodeLevel choice = new NodeLevel("Teste a Sorte", new Choice(myPokemon));

    // Nós da árvore
    root = new DefaultMutableTreeNode(battle1);
    DefaultMutableTreeNode nodeTree1 = new DefaultMutableTreeNode(battle2);
    DefaultMutableTreeNode nodeTree2 = new DefaultMutableTreeNode(battle3);
    DefaultMutableTreeNode nodeTree3 = new DefaultMutableTreeNode(battle4);

    DefaultMutableTreeNode nodeTree4 = new DefaultMutableTreeNode(store1);
    DefaultMutableTreeNode nodeTree5 = new DefaultMutableTreeNode(fire1);
    DefaultMutableTreeNode nodeTree6 = new DefaultMutableTreeNode(store2);
    DefaultMutableTreeNode nodeTree7 = new DefaultMutableTreeNode(fire2);
    DefaultMutableTreeNode nodeTree8 = new DefaultMutableTreeNode(store3);
    DefaultMutableTreeNode nodeTree9 = new DefaultMutableTreeNode(fire3);

    DefaultMutableTreeNode nodeTree10 = new DefaultMutableTreeNode(battle5);
    DefaultMutableTreeNode nodeTree11 = new DefaultMutableTreeNode(battle6);
    DefaultMutableTreeNode nodeTree12 = new DefaultMutableTreeNode(battle5);
    DefaultMutableTreeNode nodeTree13 = new DefaultMutableTreeNode(battle11);
    DefaultMutableTreeNode nodeTree14 = new DefaultMutableTreeNode(battle7);
    DefaultMutableTreeNode nodeTree15 = new DefaultMutableTreeNode(battle8);
    DefaultMutableTreeNode nodeTree16 = new DefaultMutableTreeNode(battle7);
    DefaultMutableTreeNode nodeTree17 = new DefaultMutableTreeNode(battle11);
    DefaultMutableTreeNode nodeTree18 = new DefaultMutableTreeNode(battle9);
    DefaultMutableTreeNode nodeTree19 = new DefaultMutableTreeNode(battle10);
    DefaultMutableTreeNode nodeTree20 = new DefaultMutableTreeNode(battle9);
    DefaultMutableTreeNode nodeTree21 = new DefaultMutableTreeNode(battle11);

    DefaultMutableTreeNode nodeTree22 = new DefaultMutableTreeNode(choice);

    // Início
    root.add(nodeTree22);
    nodeTree22.add(nodeTree1);
    nodeTree22.add(nodeTree2);
    nodeTree22.add(nodeTree3);
    
    // Rota do fogo
    nodeTree1.add(nodeTree4);
    nodeTree1.add(nodeTree5);

    nodeTree4.add(nodeTree10);
    nodeTree4.add(nodeTree11);
    nodeTree5.add(nodeTree12);
    nodeTree5.add(nodeTree13);

    // Rota da floresta
    nodeTree2.add(nodeTree6);
    nodeTree2.add(nodeTree7);

    nodeTree6.add(nodeTree14);
    nodeTree6.add(nodeTree15);
    nodeTree7.add(nodeTree16);
    nodeTree7.add(nodeTree17);

    // Rota do mar
    nodeTree3.add(nodeTree8);
    nodeTree3.add(nodeTree9);

    nodeTree8.add(nodeTree18);
    nodeTree8.add(nodeTree19);
    nodeTree9.add(nodeTree20);
    nodeTree9.add(nodeTree21);
  }
}
