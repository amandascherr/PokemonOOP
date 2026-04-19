package effects;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import cards.ConfusionCard;
import cards.DamageCard;
import cards.PoisonCard;
import entities.Enemy;
import entities.Hero;
import handlers.Battle;
import handlers.CardHandler;
import observer.Publisher;

public class EffectTest {

  @Test
  void testPoisonEffect(){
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

  
