package map;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class GameMapTest {

  /**
   * Testa se o mapa foi construído corretamente.
   */
   @Test
  void tesBuildtMap()
  {
    GameMap map = new GameMap(null);

    assertTrue(map.getTreeSize() == 23);
  }

  /**
   * Testa o caminho no mapa.
   */
  @Test
  void testPathMap(){
    GameMap map = new GameMap(null);
    ArrayList<Integer> path = new ArrayList<Integer>();
    path.add(0);
    path.add(0);
    path.add(1);

    map.setPath(path);
    NodeLevel node = (map.getCurrentNode());
    System.out.println(node.getName());
    assertTrue(node.getName().equals("Fogueira Fogueira"));
  }
  
}
