package handlers;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import cards.ConfusionCard;
import cards.DamageCard;
import cards.PoisonCard;
import cards.ShieldCard;
import entities.Enemy;
import entities.Hero;
import map.GameMap;
import map.NodeLevel;
import observer.Publisher;
import tools.Printer;

public class Tests {
  
 
  @Test
  void testUseCard(){
    String red = "\u001B[31m";  
    Hero myPokemon = new Hero("Pikachu", 80, 30, red);
    CardHandler handler = myPokemon.getCardHandler();

    handler.addCard(new DamageCard("Choque do Trovão", 0, 4, 12));
    handler.addCard(new DamageCard("Trovoada", 1, 3, 10));
    handler.addCard(new ShieldCard("Para-raio", 3, 6, 10));
    handler.addCard(new DamageCard("Trovoada", 1, 3, 10));


    Enemy enemy = new Enemy("Blastoise", 100, 3, "Canhão d'água", red);

    int bef_int = enemy.getLife();
    handler.buyCurCard();
    myPokemon.use(0, enemy);

    assertTrue(enemy.getLife() <= bef_int - 12 && enemy.getLife() >= bef_int - 19);
    bef_int = enemy.getLife(); 
    handler.buyCurCard();
    handler.useCard(myPokemon, 0, enemy);
    assertEquals(enemy.getLife() <= bef_int - 10 && enemy.getLife() >= bef_int - (10 * 1.6), true);

    handler.buyCurCard();
    handler.useCard(myPokemon, 0, enemy);

    assertTrue(myPokemon.getShield() > 0);

    assertEquals(handler.getDeckSize(), 1);
    assertEquals(handler.getDiscardSize(), 3);
  }

  @Test
  void testEffect(){
    String red = "\u001B[31m";  
    Hero myPokemon = new Hero("Pikachu", 80, 30, red);
    CardHandler handler = myPokemon.getCardHandler();
    Publisher publisher = new Publisher();
    handler.addCard(new PoisonCard("Picada Venenosa",0, 2, publisher));
    handler.addCard(new DamageCard("Trovoada", 1, 3, 10));

    Enemy enemy = new Enemy("Blastoise", 100, 3, "Canhão d'água", red);

    handler.buyCurCard();
    myPokemon.use(0, enemy);

    
    assertTrue(enemy.getEffectsName().size() == 1);
    assertTrue(enemy.getEffectsName().get(0).equals("Envenenado"));
    int bef_life = enemy.getLife();
    publisher.sendNotification("EndPlayer");
    assertTrue(enemy.getLife() == bef_life - 4);
    publisher.sendNotification("EndPlayer");
    assertTrue(enemy.getLife() == bef_life - 8);
    publisher.sendNotification("EndPlayer");
    assertTrue(enemy.getLife() == bef_life - 12);
    assertTrue(enemy.getEffectsName().isEmpty());

  }

  @Test
  void tesBuildtMap()
  {
    GameMap map = new GameMap();

    assertTrue(map.getTreeSize() == 11);
  }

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

  @Test
  void testEnemyShift(){
    Battle battle = new Battle();
    String red = "\u001B[31m";  
    Enemy enemy = new Enemy("Blastoise", 100, 3, "Canhão d'água", red);
    Hero myPokemon = new Hero("Pikachu", 80, 30, red);
    Publisher publisher = new Publisher();
    ArrayList<Enemy> enemiesList = new ArrayList<Enemy>();
    enemiesList.add(enemy);

    enemy.decideNextMove();

    battle.enemyShift(myPokemon, enemy, publisher, enemiesList);
    int bef_life = myPokemon.getLife();
    int decision = enemy.decision;
        if (decision == 3) {
            assertTrue(enemy.getShield() == 6);
            assertTrue(myPokemon.getLife() <= 77 && myPokemon.getLife() >= 75);
          } else if (decision == 2){
            assertTrue(myPokemon.getEffectsName().get(0).equals("Envenenado"));
        } else {
            assertTrue(myPokemon.getLife() <= 72 && myPokemon.getLife() >= 68);
        }
  }

  @Test
  void testConfusionEffect()
  {
    String red = "\u001B[31m";  
    Hero myPokemon = new Hero("Pikachu", 80, 30, red);
    CardHandler handler = myPokemon.getCardHandler();
    Publisher publisher = new Publisher();
    handler.addCard(new ConfusionCard("Raio Confuso",0, 2, publisher));
    handler.addCard(new DamageCard("Trovoada",1, 3, 10));
    Battle battle = new Battle();


    Enemy enemy = new Enemy("Blastoise", 100, 3, "Canhão d'água", red);
    ArrayList<Enemy> enemiesList = new ArrayList<Enemy>();
    enemiesList.add(enemy);
    handler.buyCurCard();
    myPokemon.use(0, enemy);
    assertTrue(enemy.getEffectsName().size() == 1);
    assertTrue(enemy.getEffectsName().get(0).equals("Confuso"));

    publisher.sendNotification("EndPlayer");
    int bef_life = enemy.getLife();
    battle.enemyShift(myPokemon, enemy, publisher, enemiesList);
    assertTrue(enemy.getLife() <= 95 && enemy.getLife() >= 92);
    assertTrue(enemy.getState().equals("confused"));
    publisher.sendNotification("EndEnemy");
    assertTrue(enemy.getState().equals("normal"));
    assertTrue(enemy.getEffectsName().isEmpty());
  }

}
