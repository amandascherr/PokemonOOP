package events.strategy;

import java.util.Random;

import cards.Card;
import entities.Hero;
import handlers.CardHandler;
import tools.Printer;

public class ConcreteStrategyCard implements Strategy {

  /**
   * Representa a escolha referente a ganhar ou perder a carta.
   * 60% de chance de ganhar carta, 40 % de chance de perder uma carta.
   * @param myPokemon É o jogador. 
   * @param luck Sorte do jogador
   */
  @Override
  public void execute(Hero myPokemon, boolean luck) {
    Random random = new Random();
    if (luck){
      // Ganha carta
      Card card = CardHandler.everyCard.get(random.nextInt(CardHandler.everyCard.size()));
      myPokemon.getCardHandler().addCard(card);
      Printer.typingEffect("Voce recebeu a carta " + card.getName() + "!\n", 30);
    } else {
      // Perde Carta
      
      Card card = myPokemon.getCardHandler().removeCard();
      Printer.typingEffect("A carta: " + card.getName() + " foi removida do seu deck!\n", 30);
    }
  }
}
