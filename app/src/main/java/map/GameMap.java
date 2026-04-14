package map;

import java.util.ArrayList;

import javax.swing.tree.DefaultMutableTreeNode;

import entities.Enemy;
import tools.Printer;

public class GameMap {
  
  private DefaultMutableTreeNode root;
  private DefaultMutableTreeNode currentNode;




  public GameMap(){
    initNodes();
    this.currentNode = root;

  }

  public void printNextNodes(){
    Printer.typingEffect("Escolha para qual fase voce irá: \n", 50);
    for (int i = 0; i < currentNode.getChildCount(); i++){
      DefaultMutableTreeNode node_i = (DefaultMutableTreeNode)currentNode.getChildAt(i);
      NodeLevel obj = (NodeLevel) node_i.getUserObject();
      System.out.printf("[%d] %s\n", i, obj.getName());
    }
  }

  public void moveNode(int index){
    this.currentNode = (DefaultMutableTreeNode)currentNode.getChildAt(index);
  }

  public ArrayList<Enemy> getEnemList(){
    NodeLevel node = (NodeLevel) currentNode.getUserObject();
    return node.getEnemies();
  }

   private void initNodes(){
    NodeLevel node1 = new NodeLevel("Jardim Hostil");
    NodeLevel node2 = new NodeLevel("Oceano Asqueroso1");
    NodeLevel node3 = new NodeLevel("Oceano Asqueroso2");
    NodeLevel node4 = new NodeLevel("Oceano Asqueroso3");
    NodeLevel node5 = new NodeLevel("Oceano Asqueroso4");
    NodeLevel node6 = new NodeLevel("Oceano Asqueroso5");
    NodeLevel node7 = new NodeLevel("Oceano Asqueroso6");
    NodeLevel node8 = new NodeLevel("Oceano Asqueroso7");
    NodeLevel node9 = new NodeLevel("Oceano Asqueroso8");
    NodeLevel node10 = new NodeLevel("Oceano Asqueroso9");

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


    



    // node1
    node1.addEnemy(new Enemy("Bulbasaur", 1, 3, "Vinhas", "\u001B[31m"));
    // node2
    node2.addEnemy(new Enemy("Squirtle", 1, 3, "Vinhas", "\u001B[31m"));
    // node3
    node3.addEnemy(new Enemy("Bulbasaur", 1, 3, "Vinhas", "\u001B[31m"));
    // node4
    node4.addEnemy(new Enemy("Bulbasaur", 1, 3, "Vinhas", "\u001B[31m"));
    // node5
    node5.addEnemy(new Enemy("Bulbasaur", 1, 3, "Vinhas", "\u001B[31m"));
    // node6
    node6.addEnemy(new Enemy("Bulbasaur", 1, 3, "Vinhas", "\u001B[31m"));
    // node7
    node7.addEnemy(new Enemy("Bulbasaur", 1, 3, "Vinhas", "\u001B[31m"));
    // node8
    node8.addEnemy(new Enemy("Bulbasaur", 1, 3, "Vinhas", "\u001B[31m"));
    // node9
    node9.addEnemy(new Enemy("Bulbasaur", 1, 3, "Vinhas", "\u001B[31m"));
    // node10
    node10.addEnemy(new Enemy("Bulbasaur", 1, 3, "Vinhas", "\u001B[31m"));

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
    

  }

  

}
