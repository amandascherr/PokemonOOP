package map;

import java.util.ArrayList;

import javax.swing.tree.DefaultMutableTreeNode;

import entities.Enemy;

public class GameMap {
  
  private DefaultMutableTreeNode root;
  private DefaultMutableTreeNode currentNode;




  public GameMap(){
    initNodes();
    this.currentNode = root;

  }

  public void printNextNodes(){
    for (int i = 0; i < currentNode.getChildCount(); i++){
      DefaultMutableTreeNode node_i = (DefaultMutableTreeNode)currentNode.getChildAt(i);
      NodeLevel obj = (NodeLevel) node_i.getUserObject();
      System.out.printf("[%d] %s", i, obj.getName());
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



    // node1
    node1.addEnemy(new Enemy("Bulbasaur", 20, 3, "Vinhas", "\u001B[31m"));
    // node2
    node2.addEnemy(new Enemy("Squirtle", 20, 3, "Vinhas", "\u001B[31m"));

    root = new DefaultMutableTreeNode(node1);
    root.add(new DefaultMutableTreeNode(node2));

  }

  

}
