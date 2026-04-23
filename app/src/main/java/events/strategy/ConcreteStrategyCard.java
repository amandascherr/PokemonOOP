package events.strategy;

import java.util.Random;

import entities.Hero;
import handlers.CardHandler;

public class ConcreteStrategyCard implements Strategy {

  /**
   * Representa a escolha referente a ganhar ou perder a carta.
   * 60% de chance de ganhar carta, 40 % de chance de perder uma carta.
   * @param myPokemon É o jogador. 
   */
  @Override
  public void execute(Hero myPokemon) {
    Random random = new Random();
    int randomNumber = random.nextInt(100);
    if (randomNumber >= 60){
      // Ganha carta
      myPokemon.getCardHandler().addCard(CardHandler.everyCard.get(random.nextInt(CardHandler.everyCard.size())));
    } else {
      // Perde Carta
      myPokemon.getCardHandler().removeCard();
    }
  }
  
}
