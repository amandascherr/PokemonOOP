package map;

import java.util.ArrayList;

import entities.Enemy;

/**
 * Classe para controlar as informações de um nó no mapa.
 * 
 * @version 4.0
 */
public class NodeLevel {
  
    ArrayList<Enemy> enemiesList = new ArrayList<>();




    public void addEnemy(Enemy enemy){
      enemiesList.add(enemy);
    }

    public ArrayList<Enemy> getEnemies(){
      ArrayList<Enemy> enemiesCopy = new ArrayList<>();
      for (int i =0; i < enemiesCopy.size(); i++){
        enemiesCopy.add(enemiesList.get(i));
      }

      return enemiesCopy;
    }

}
