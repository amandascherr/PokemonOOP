package handlers;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import entities.Enemy;
import entities.Hero;
import events.Battle;
import observer.Publisher;

public class BattleTest {

  /**
   * Testa o funcionamento do turno do inimigo.
   */
  @Test
  void testEnemyShift(){
    String red = "\u001B[31m";  
    Enemy enemy = new Enemy("Blastoise", 100, 3, "Canhão d'água", red);
    Hero myPokemon = new Hero("Pikachu", 80, 30, red);
    Publisher publisher = new Publisher();
    ArrayList<Enemy> enemiesList = new ArrayList<Enemy>();
    enemiesList.add(enemy);
    Battle battle = new Battle(myPokemon, enemiesList, null);
    enemy.decideNextMove();

    battle.enemyShift(myPokemon, enemy, publisher, enemiesList);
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

  
}
