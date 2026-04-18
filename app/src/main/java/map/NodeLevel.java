package map;

import java.util.ArrayList;

import entities.Enemy;

/**
 * Classe para controlar as informações de um nó no mapa.
 * 
 * @version 4.0
 */
public class NodeLevel {
  
    /** Lista de inimigos do nível */
    ArrayList<Enemy> enemiesList = new ArrayList<>();
    /** Nome do nível */
    private String name;

    /**
     * Construtor da Classe NodeLevel
     * 
     * @param name Nome do nível
     */
    public NodeLevel(String name){
      this.name = name;
    }

    /**
     * Adiciona um inimigo ao nível
     * 
     * @param enemy Inimigo a ser adicionado
     */
    public void addEnemy(Enemy enemy){
      enemiesList.add(enemy);
    }

    /**
     * Retorna a lista de inimigos do nível
     * 
     * @return enemiesCopy Lista de inimigos do nível
     */
    public ArrayList<Enemy> getEnemies(){
      ArrayList<Enemy> enemiesCopy = new ArrayList<>();
      for (int i =0; i < enemiesList.size(); i++){
        enemiesCopy.add(enemiesList.get(i));
      }

      return enemiesCopy;
    }

    /**
     * Retorna o nome do nível
     * 
     * @return name Nome do nível
     */
    public String getName(){
      return this.name;
    }
}
