package handlers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import cards.DamageCard;
import cards.ShieldCard;
import entities.Enemy;
import entities.Hero;

public class CardHandlerTest {
  
 
  /**
   * Testa a função UseCard do CardHandler.
   */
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
    myPokemon.use(0, enemy, null);

    assertTrue(enemy.getLife() <= bef_int - 12 && enemy.getLife() >= bef_int - 19);
    bef_int = enemy.getLife(); 
    handler.buyCurCard();
    handler.useCard(myPokemon, 0, enemy, null);
    assertEquals(enemy.getLife() <= bef_int - 10 && enemy.getLife() >= bef_int - (10 * 1.6), true);

    handler.buyCurCard();
    handler.useCard(myPokemon, 0, enemy, null);

    assertTrue(myPokemon.getShield() > 0);

    assertEquals(handler.getDeckSize(), 1);
    assertEquals(handler.getDiscardSize(), 3);
  }

}
