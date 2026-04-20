package map;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

public class GameMapTest {


  /**
   * Testa se o mapa foi construído corretamente.
   */
   @Test
  void tesBuildtMap()
  {
    GameMap map = new GameMap();

    assertTrue(map.getTreeSize() == 11);
  }

  /**
   * Testa o caminho no mapa.
   */
  @Test
  void testPathMap(){
    GameMap map = new GameMap();
    ArrayList<Integer> path = new ArrayList<Integer>();
    path.add(0);
    path.add(1);

    map.setPath(path);
    NodeLevel node = (NodeLevel)(map.getCurrentNode().getUserObject());
    System.out.println(node.getName());
    assertTrue(node.getName().equals("Lava Impiedosa"));
  }
  
}
